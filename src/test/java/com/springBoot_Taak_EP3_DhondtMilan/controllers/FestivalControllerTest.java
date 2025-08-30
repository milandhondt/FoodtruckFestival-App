package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import domain.Festival;
import domain.Gebruiker;
import service.FestivalService;
import service.GebruikerService;
import service.InschrijvingService;
import service.StandhouderService;
import util.Categorie;
import util.Locatie;

@SpringBootTest
@AutoConfigureMockMvc
class FestivalControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private FestivalService festivalService;

	@MockitoBean
	private StandhouderService standhouderService;

	@MockitoBean
	private GebruikerService gebruikerService;

	@MockitoBean
	private InschrijvingService inschrijvingService;

	private Festival mockFestival;
	private Gebruiker mockGebruiker;

	@BeforeEach
	void setUp() {
		mockFestival = mock(Festival.class);
		when(mockFestival.getId()).thenReturn(1L);

		mockGebruiker = new Gebruiker();
		mockGebruiker.setId(1L);
		mockGebruiker.setUsername("testuser");
	}

	@Nested
	class ShowHomeScreenTests {

		@Test
		void testShowHomeScreen_ShouldReturnFestivalsView() throws Exception {
			when(festivalService.getAllSortedByDateAndTime()).thenReturn(List.of(mockFestival));

			mockMvc.perform(get("/festivals").with(user("testuser"))).andExpect(status().isOk())
					.andExpect(view().name("festivals")).andExpect(model().attributeExists("festivals"));

			verify(festivalService).getAllSortedByDateAndTime();
		}
	}

	@Nested
	class DisplayEventDetailsTests {

		@Test
		void testDisplayEventDetails_WithoutAuthentication_ShouldRedirect() throws Exception {
			when(festivalService.findById(1L)).thenReturn(mockFestival);

			mockMvc.perform(get("/festivals/1")).andExpect(status().is3xxRedirection());
		}

		@Test
		void testDisplayEventDetails_WithAuthentication_ShouldAddUserAttributes() throws Exception {
			when(festivalService.findById(1L)).thenReturn(mockFestival);
			when(gebruikerService.findByUsername("testuser")).thenReturn(mockGebruiker);
			when(festivalService.isIngeschreven(mockGebruiker, 1L)).thenReturn(true);
			when(festivalService.heeftReviewGeschreven(mockGebruiker, 1L)).thenReturn(false);

			mockMvc.perform(get("/festivals/1").with(user("testuser"))).andExpect(status().isOk())
					.andExpect(view().name("festivalDetails"))
					.andExpect(model().attributeExists("isIngeschreven", "heeftGeenReviewGeschreven"));
		}
	}

	@Nested
	class CreateFestivalFormTests {

		@Test
		void testCreateFestivalForm_ShouldShowForm() throws Exception {
			when(standhouderService.getAllStandhouders()).thenReturn(List.of());
			mockMvc.perform(get("/festivals/create").with(user("admin").roles("ADMIN"))).andExpect(status().isOk())
					.andExpect(view().name("addOrEditFestival"))
					.andExpect(model().attributeExists("festival", "editing", "alleStandhouders", "alleLocaties",
							"alleCategorieen"))
					.andExpect(model().attribute("alleLocaties", Locatie.values()))
					.andExpect(model().attribute("alleCategorieen", Categorie.values()));
		}
	}

	@Nested
	class EditFestivalFormTests {

		@Test
		void testEditFestivalForm_ShouldShowForm() throws Exception {
			when(festivalService.findById(1L)).thenReturn(mockFestival);
			when(standhouderService.getAllStandhouders()).thenReturn(List.of());

			mockMvc.perform(get("/festivals/edit/1").with(user("admin").roles("ADMIN"))).andExpect(status().isOk())
					.andExpect(view().name("addOrEditFestival")).andExpect(model().attributeExists("festival",
							"editing", "alleStandhouders", "alleLocaties", "alleCategorieen"));
		}
	}

	@Nested
	class CreateFestivalTests {

		@Test
		void testCreateFestival_ValidData_ShouldSaveFestival() throws Exception {
			doNothing().when(festivalService).save(any(Festival.class));

			mockMvc.perform(post("/festivals/create").with(user("admin").roles("ADMIN")).with(csrf())
					.param("naam", "Testfestival").param("datum", "2025-08-20")).andExpect(status().isOk());
		}

		@Test
		void testCreateFestival_InvalidData_ShouldReturnFormWithErrors() throws Exception {
			when(standhouderService.getAllStandhouders()).thenReturn(List.of());

			mockMvc.perform(post("/festivals/create").with(user("admin").roles("ADMIN")).with(csrf()).param("naam", ""))
					.andExpect(status().isOk()).andExpect(view().name("addOrEditFestival"))
					.andExpect(model().hasErrors());

			verify(festivalService, never()).save(any(Festival.class));
		}
	}

	@Nested
	class EditFestivalTests {

		@Test
		void testEditFestival_ValidData_ShouldSaveFestival() throws Exception {
			doNothing().when(festivalService).save(any(Festival.class));

			mockMvc.perform(post("/festivals/edit/1").with(user("admin").roles("ADMIN")).with(csrf())
					.param("naam", "Bewerkt festival").param("datum", "2025-08-21")).andExpect(status().isOk());
		}

		@Test
		void testEditFestival_InvalidData_ShouldReturnFormWithErrors() throws Exception {
			when(standhouderService.getAllStandhouders()).thenReturn(List.of());

			mockMvc.perform(post("/festivals/edit/1").with(user("admin").roles("ADMIN")).with(csrf()).param("naam", ""))
					.andExpect(status().isOk()).andExpect(view().name("addOrEditFestival"))
					.andExpect(model().hasErrors());

			verify(festivalService, never()).save(any(Festival.class));
		}
	}
}
