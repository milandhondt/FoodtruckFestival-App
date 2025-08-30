package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;
import static util.initFormatter.DATE_FORMATTER;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.servlet.MockMvc;

import com.springBoot_Taak_EP3_DhondtMilan.advice.RestErrorAdvice;

import domain.Festival;
import domain.Standhouder;
import exceptions.CategorieOngeldigException;
import exceptions.FestivalNotFoundException;
import service.FestivalService;
import util.Categorie;
import util.Locatie;

@SpringBootTest
public class FestivalRestControllerTest {

	@Mock
	private FestivalService mockFestivalService;

	private FestivalRestController festivalController;
	private MockMvc mockMvc;

	private static final String TEST_CATEGORIE = "ITALIAANS";
	private final LocalDate TEST_DATE = LocalDate.of(2025, 8, 25);
	private final LocalTime TEST_TIME = LocalTime.of(15, 0);
	private final LocalDate TEST_DATE2 = LocalDate.of(2025, 8, 30);
	private final LocalTime TEST_TIME2 = LocalTime.of(18, 0);
	private final List<Standhouder> TEST_STANDHOUDERS = List.of(new Standhouder("Standhouder 1"),
			new Standhouder("Standhouder 2"));

	private final String FORMATTED_DATE = TEST_DATE.format(DATE_FORMATTER);

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);
		festivalController = new FestivalRestController();
		mockMvc = standaloneSetup(festivalController).setControllerAdvice(new RestErrorAdvice()).build();
		ReflectionTestUtils.setField(festivalController, "festivalService", mockFestivalService);
	}

	@Test
	public void testGetFestivalsByCategory_emptyResult() throws Exception {
		Mockito.when(mockFestivalService.getFestivalsByCategorie(TEST_CATEGORIE)).thenReturn(new ArrayList<>());

		mockMvc.perform(get("/api/festivals/" + TEST_CATEGORIE)).andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray()).andExpect(jsonPath("$").isEmpty());

		Mockito.verify(mockFestivalService).getFestivalsByCategorie(TEST_CATEGORIE);
	}

	@Test
	public void testGetFestivalsByCategory_singleResult() throws Exception {
		Festival festival = new Festival("Testfestival", TEST_DATE, TEST_TIME, "100", "120", 150, 25.50, Locatie.GENT,
				Categorie.ITALIAANS, TEST_STANDHOUDERS);

		String verwachteDatum = DATE_FORMATTER.format(festival.getDatum());

		Mockito.when(mockFestivalService.getFestivalsByCategorie(TEST_CATEGORIE)).thenReturn(List.of(festival));

		mockMvc.perform(get("/api/festivals/" + TEST_CATEGORIE)).andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray()).andExpect(jsonPath("$").isNotEmpty())
				.andExpect(jsonPath("$[0].naam").value("Testfestival"))
				.andExpect(jsonPath("$[0].datum").value(verwachteDatum)).andExpect(jsonPath("$[0].tijd").value("15:00"))
				.andExpect(jsonPath("$[0].festivalCode1").value("100"))
				.andExpect(jsonPath("$[0].festivalCode2").value("120"))
				.andExpect(jsonPath("$[0].beschikbareTickets").value(150))
				.andExpect(jsonPath("$[0].prijs").value(25.50)).andExpect(jsonPath("$[0].locatie").value("GENT"))
				.andExpect(jsonPath("$[0].categorie").value("ITALIAANS"))
				.andExpect(jsonPath("$[0].standhouders").isArray())
				.andExpect(jsonPath("$[0].standhouders").isNotEmpty())
				.andExpect(jsonPath("$[0].standhouders[0].naam").value("Standhouder 1"))
				.andExpect(jsonPath("$[0].standhouders[1].naam").value("Standhouder 2"));

		Mockito.verify(mockFestivalService).getFestivalsByCategorie(TEST_CATEGORIE);

	}

	@Test
	public void testGetFestivalsByCategory_multipleResults() throws Exception {
		Festival festival = new Festival("Testfestival", TEST_DATE, TEST_TIME, "100", "120", 150, 25.50, Locatie.GENT,
				Categorie.ITALIAANS, TEST_STANDHOUDERS);
		Festival festival2 = new Festival("Testfestival2", TEST_DATE2, TEST_TIME2, "120", "123", 200, 20.00,
				Locatie.ANTWERPEN, Categorie.ITALIAANS, TEST_STANDHOUDERS);
		Festival festival3 = new Festival("Testfestival3", TEST_DATE, TEST_TIME, "100", "120", 150, 25.50,
				Locatie.BRUGGE, Categorie.ITALIAANS, TEST_STANDHOUDERS);
		Festival festival4 = new Festival("Testfestival4", TEST_DATE2, TEST_TIME2, "120", "123", 200, 20.00,
				Locatie.BRUSSEL, Categorie.ITALIAANS, TEST_STANDHOUDERS);

		String verwachteDatum = DATE_FORMATTER.format(festival.getDatum());
		String verwachteDatum2 = DATE_FORMATTER.format(festival2.getDatum());

		List<Festival> festivalList = List.of(festival, festival2, festival3, festival4);

		Mockito.when(mockFestivalService.getFestivalsByCategorie(TEST_CATEGORIE)).thenReturn(festivalList);

		mockMvc.perform(get("/api/festivals/" + TEST_CATEGORIE)).andExpect(status().isOk())
				.andExpect(jsonPath("$").isArray()).andExpect(jsonPath("$.length()").value(4))

				.andExpect(jsonPath("$[0].naam").value("Testfestival"))
				.andExpect(jsonPath("$[0].datum").value(verwachteDatum)).andExpect(jsonPath("$[0].tijd").value("15:00"))
				.andExpect(jsonPath("$[0].festivalCode1").value("100"))
				.andExpect(jsonPath("$[0].festivalCode2").value("120"))
				.andExpect(jsonPath("$[0].beschikbareTickets").value(150))
				.andExpect(jsonPath("$[0].prijs").value(25.50)).andExpect(jsonPath("$[0].locatie").value("GENT"))
				.andExpect(jsonPath("$[0].categorie").value("ITALIAANS"))
				.andExpect(jsonPath("$[0].standhouders").isArray())
				.andExpect(jsonPath("$[0].standhouders").isNotEmpty())
				.andExpect(jsonPath("$[0].standhouders[0].naam").value("Standhouder 1"))
				.andExpect(jsonPath("$[0].standhouders[1].naam").value("Standhouder 2"))

				.andExpect(jsonPath("$[1].naam").value("Testfestival2"))
				.andExpect(jsonPath("$[1].datum").value(verwachteDatum2))
				.andExpect(jsonPath("$[1].tijd").value("18:00")).andExpect(jsonPath("$[1].festivalCode1").value("120"))
				.andExpect(jsonPath("$[1].festivalCode2").value("123"))
				.andExpect(jsonPath("$[1].beschikbareTickets").value(200))
				.andExpect(jsonPath("$[1].prijs").value(20.00)).andExpect(jsonPath("$[1].locatie").value("ANTWERPEN"))
				.andExpect(jsonPath("$[1].categorie").value("ITALIAANS"))
				.andExpect(jsonPath("$[1].standhouders").isArray())
				.andExpect(jsonPath("$[1].standhouders").isNotEmpty())
				.andExpect(jsonPath("$[1].standhouders[0].naam").value("Standhouder 1"))
				.andExpect(jsonPath("$[1].standhouders[1].naam").value("Standhouder 2"))

				.andExpect(jsonPath("$[2].naam").value("Testfestival3"))
				.andExpect(jsonPath("$[2].datum").value(verwachteDatum)).andExpect(jsonPath("$[2].tijd").value("15:00"))
				.andExpect(jsonPath("$[2].festivalCode1").value("100"))
				.andExpect(jsonPath("$[2].festivalCode2").value("120"))
				.andExpect(jsonPath("$[2].beschikbareTickets").value(150))
				.andExpect(jsonPath("$[2].prijs").value(25.50)).andExpect(jsonPath("$[2].locatie").value("BRUGGE"))
				.andExpect(jsonPath("$[2].categorie").value("ITALIAANS"))
				.andExpect(jsonPath("$[2].standhouders").isArray())
				.andExpect(jsonPath("$[2].standhouders").isNotEmpty())
				.andExpect(jsonPath("$[2].standhouders[0].naam").value("Standhouder 1"))
				.andExpect(jsonPath("$[2].standhouders[1].naam").value("Standhouder 2"))

				.andExpect(jsonPath("$[3].naam").value("Testfestival4"))
				.andExpect(jsonPath("$[3].datum").value(verwachteDatum2))
				.andExpect(jsonPath("$[3].tijd").value("18:00")).andExpect(jsonPath("$[3].festivalCode1").value("120"))
				.andExpect(jsonPath("$[3].festivalCode2").value("123"))
				.andExpect(jsonPath("$[3].beschikbareTickets").value(200))
				.andExpect(jsonPath("$[3].prijs").value(20.00)).andExpect(jsonPath("$[3].locatie").value("BRUSSEL"))
				.andExpect(jsonPath("$[3].categorie").value("ITALIAANS"))
				.andExpect(jsonPath("$[3].standhouders").isArray())
				.andExpect(jsonPath("$[3].standhouders").isNotEmpty())
				.andExpect(jsonPath("$[3].standhouders[0].naam").value("Standhouder 1"))
				.andExpect(jsonPath("$[3].standhouders[1].naam").value("Standhouder 2"));

		Mockito.verify(mockFestivalService).getFestivalsByCategorie(TEST_CATEGORIE);

	}

	@Test
	public void testGetFestivalsByCategory_invalidCategory() throws Exception {
		String ongeldigeCategorie = "ONGELDIG";

		Mockito.when(mockFestivalService.getFestivalsByCategorie(ongeldigeCategorie))
				.thenThrow(new CategorieOngeldigException());

		mockMvc.perform(get("/api/festivals/" + ongeldigeCategorie)).andExpect(status().isBadRequest());

		Mockito.verify(mockFestivalService).getFestivalsByCategorie(ongeldigeCategorie);
	}

	@ParameterizedTest
	@ValueSource(longs = { 1L, 2L, 5L, 99L })
	public void testGetAantalTickets_validId_returnsAantalTickets(Long festivalId) throws Exception {
		Integer expectedTickets = 42;
		Mockito.when(mockFestivalService.getAantalTickets(festivalId)).thenReturn(expectedTickets);

		mockMvc.perform(get("/api/festivals/" + festivalId + "/tickets")).andExpect(status().isOk())
				.andExpect(content().string(expectedTickets.toString()));

		Mockito.verify(mockFestivalService).getAantalTickets(festivalId);
	}

	@Test
	public void testGetAantalTickets_largeNumber_success() throws Exception {
		Long festivalId = 100L;
		Integer largeNumber = 5000;
		Mockito.when(mockFestivalService.getAantalTickets(festivalId)).thenReturn(largeNumber);

		mockMvc.perform(get("/api/festivals/" + festivalId + "/tickets")).andExpect(status().isOk())
				.andExpect(content().string("5000"));

		Mockito.verify(mockFestivalService).getAantalTickets(festivalId);
	}

	@Test
	public void testGetAantalTickets_festivalNotFound_throwsException() throws Exception {
		Long invalidId = 999L;
		Mockito.when(mockFestivalService.getAantalTickets(invalidId)).thenThrow(new FestivalNotFoundException());

		Exception thrown = Assertions.assertThrows(Exception.class, () -> {
			mockMvc.perform(get("/api/festivals/" + invalidId + "/tickets")).andReturn();
		});

		Assertions.assertTrue(thrown.getCause() instanceof FestivalNotFoundException);
		Mockito.verify(mockFestivalService).getAantalTickets(invalidId);
	}

	@Test
	public void testGetAantalTickets_zeroTickets_success() throws Exception {
		Long festivalId = 10L;
		Integer zeroTickets = 0;
		Mockito.when(mockFestivalService.getAantalTickets(festivalId)).thenReturn(zeroTickets);

		mockMvc.perform(get("/api/festivals/" + festivalId + "/tickets")).andExpect(status().isOk())
				.andExpect(content().string("0"));

		Mockito.verify(mockFestivalService).getAantalTickets(festivalId);
	}

}
