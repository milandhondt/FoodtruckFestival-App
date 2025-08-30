package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import domain.Festival;
import domain.Gebruiker;
import domain.Review;
import jakarta.validation.Valid;
import service.FestivalService;
import service.GebruikerService;
import service.ReviewService;

@Controller
@RequestMapping("/festivals/reviews")
public class ReviewController {

	@Autowired
	private ReviewService reviewService;

	@Autowired
	private FestivalService festivalService;

	@Autowired
	private GebruikerService gebruikerService;

	@GetMapping("/{id}")
	public String showReviews(@PathVariable Long id, Model model, Authentication authentication) {
		List<Review> reviews = reviewService.findByFestivalIdSorted(id);
		double gemiddeldeScore = reviewService.berekenGemiddeldeScore(id);

		model.addAttribute("festivalId", id);
		model.addAttribute("reviews", reviews);
		model.addAttribute("gemiddeldeScore", gemiddeldeScore);

		if (authentication != null) {
			Gebruiker gebruiker = gebruikerService.findByUsername(authentication.getName());

			boolean isIngeschreven = festivalService.isIngeschreven(gebruiker, id);
			model.addAttribute("isIngeschreven", isIngeschreven);

			boolean heeftReviewGeschreven = festivalService.heeftReviewGeschreven(gebruiker, id);
			model.addAttribute("heeftGeenReviewGeschreven", !heeftReviewGeschreven);

			Festival festival = festivalService.findById(id);
			model.addAttribute("heeftPlaatsGevonden", festival.heeftPlaatsGevonden());
		}

		return "reviews";
	}

	@GetMapping("/create/{id}")
	public String createReviewForm(@PathVariable Long id, Model model) {
		model.addAttribute("festivalId", id);
		model.addAttribute("review", new Review());
		return "reviewForm";
	}

	@PostMapping("/create/{id}")
	public String submitReview(@PathVariable Long id, @Valid @ModelAttribute("review") Review review,
			Authentication authentication, Model model) {

		Gebruiker gebruiker = gebruikerService.findByUsername(authentication.getName());
		Festival festival = festivalService.findById(id);

		review.setGebruiker(gebruiker);
		review.setFestival(festival);

		reviewService.save(review);

		return "redirect:/festivals/reviews/" + id;
	}

}