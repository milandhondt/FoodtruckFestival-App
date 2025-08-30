package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.Locale;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.MessageSource;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import domain.Festival;
import domain.Gebruiker;
import service.FestivalService;
import service.GebruikerService;
import service.InschrijvingService;

@SpringBootTest
@AutoConfigureMockMvc
public class InschrijvingControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@SuppressWarnings("removal")
	@MockBean
	private InschrijvingService inschrijvingService;

	@SuppressWarnings("removal")
	@MockBean
	private FestivalService festivalService;

	@SuppressWarnings("removal")
	@MockBean
	private GebruikerService gebruikerService;

	@SuppressWarnings("removal")
	@MockBean
	private MessageSource messageSource;

	@InjectMocks
	private InschrijvingController inschrijvingController;

	private Festival testFestival;
	private Gebruiker testGebruiker;

	@BeforeEach
	public void setup() {
		testFestival = new Festival();
		testFestival.setId(1L);
		testFestival.setNaam("Test Festival");

		testGebruiker = new Gebruiker();
		testGebruiker.setId(10L);
		testGebruiker.setUsername("testuser");
	}

	@Test
	@WithMockUser(username = "testuser", roles = { "USER" })
	public void showEnlist_ShouldReturnEnlistView_WithModelAttributes() throws Exception {
		when(festivalService.findById(1L)).thenReturn(testFestival);

		mockMvc.perform(get("/festivals/enlist/1")).andExpect(status().isOk()).andExpect(view().name("enlist"))
				.andExpect(model().attributeExists("inschrijving")).andExpect(model().attribute("festivalId", 1L));
	}

	@Test
	@WithMockUser(username = "testuser", roles = { "USER" })
	public void schrijfIn_ShouldSaveAndRedirect_WhenValidInput() throws Exception {
		when(gebruikerService.findByUsername("testuser")).thenReturn(testGebruiker);
		when(messageSource.getMessage(eq("inschrijving.succes"), any(Object[].class), any(Locale.class)))
				.thenReturn("Inschrijving succesvol");

		mockMvc.perform(post("/festivals/enlist/1").param("aantalTickets", "5").with(csrf()))
				.andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/festivals/1"))
				.andExpect(flash().attribute("successMessage", "Inschrijving succesvol"));
	}

	@Test
	@WithMockUser(username = "testuser", roles = { "USER" })
	public void schrijfIn_ShouldReturnForm_WhenValidationErrors() throws Exception {
		when(festivalService.findById(1L)).thenReturn(testFestival);
		when(gebruikerService.findByUsername("testuser")).thenReturn(testGebruiker);

		mockMvc.perform(post("/festivals/enlist/1").param("aantalTickets", "0").with(csrf())).andExpect(status().isOk())
				.andExpect(view().name("enlist"))
				.andExpect(model().attributeHasFieldErrors("inschrijving", "aantalTickets"))
				.andExpect(model().attribute("festivalId", 1L));
	}
}
