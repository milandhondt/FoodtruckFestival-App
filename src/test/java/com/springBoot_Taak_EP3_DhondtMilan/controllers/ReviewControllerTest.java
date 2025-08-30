package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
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
import domain.Review;
import service.FestivalService;
import service.GebruikerService;
import service.ReviewService;

@SpringBootTest
@AutoConfigureMockMvc
class ReviewControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ReviewService reviewService;

	@MockitoBean
	private FestivalService festivalService;

	@MockitoBean
	private GebruikerService gebruikerService;

	private Festival mockFestival;
	private Gebruiker mockGebruiker;
	private Review mockReview;

	@BeforeEach
	void setUp() {
		mockFestival = mock(Festival.class);
		when(mockFestival.getId()).thenReturn(1L);
		when(mockFestival.heeftPlaatsGevonden()).thenReturn(true);

		mockGebruiker = new Gebruiker();
		mockGebruiker.setId(1L);
		mockGebruiker.setUsername("testuser");

		mockReview = new Review();
		mockReview.setId(1L);
		mockReview.setBeschrijving("Leuke festival");
		mockReview.setScore(4);
	}

	@Nested
	class ShowReviewsTests {

		@Test
		void testShowReviews_WithoutAuthentication_ShouldR() throws Exception {
			when(reviewService.findByFestivalIdSorted(1L)).thenReturn(List.of(mockReview));
			when(reviewService.berekenGemiddeldeScore(1L)).thenReturn(4.0);

			mockMvc.perform(get("/festivals/reviews/1")).andExpect(status().is3xxRedirection());
		}

		@Test
		void testShowReviews_WithAuthentication_ShouldAddUserAttributes() throws Exception {
			when(reviewService.findByFestivalIdSorted(1L)).thenReturn(List.of(mockReview));
			when(reviewService.berekenGemiddeldeScore(1L)).thenReturn(4.0);
			when(gebruikerService.findByUsername("testuser")).thenReturn(mockGebruiker);
			when(festivalService.isIngeschreven(mockGebruiker, 1L)).thenReturn(true);
			when(festivalService.heeftReviewGeschreven(mockGebruiker, 1L)).thenReturn(false);
			when(festivalService.findById(1L)).thenReturn(mockFestival);
			when(mockFestival.heeftPlaatsGevonden()).thenReturn(true);

			mockMvc.perform(get("/festivals/reviews/1").with(user("testuser"))).andExpect(status().isOk())
					.andExpect(view().name("reviews")).andExpect(model().attributeExists("festivalId", "reviews",
							"gemiddeldeScore", "isIngeschreven", "heeftGeenReviewGeschreven", "heeftPlaatsGevonden"));
		}
	}

	@Nested
	class CreateReviewFormTests {

		@Test
		void testCreateReviewForm_ShouldShowForm() throws Exception {
			mockMvc.perform(get("/festivals/reviews/create/1").with(user("testuser"))).andExpect(status().isOk())
					.andExpect(view().name("reviewForm")).andExpect(model().attributeExists("festivalId", "review"));
		}

	}

	@Nested
	class SubmitReviewTests {

		@Test
		void testSubmitReview_ValidData_ShouldSaveAndRedirect() throws Exception {
			when(gebruikerService.findByUsername("testuser")).thenReturn(mockGebruiker);
			when(festivalService.findById(1L)).thenReturn(mockFestival);
			doNothing().when(reviewService).save(any(Review.class));

			mockMvc.perform(post("/festivals/reviews/create/1").with(user("testuser")).with(csrf())
					.param("titel", "Leuke festival").param("score", "5").param("commentaar", "Geweldig!"))
					.andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/festivals/reviews/1"));

			verify(reviewService, times(1)).save(any(Review.class));
		}

		@Test
		void testSubmitReview_WithoutUser_ShouldFail() throws Exception {
			mockMvc.perform(post("/festivals/reviews/create/1").with(csrf()).param("titel", "Leuke festival")
					.param("score", "5").param("commentaar", "Geweldig!")).andExpect(status().is3xxRedirection());
		}
	}
}
