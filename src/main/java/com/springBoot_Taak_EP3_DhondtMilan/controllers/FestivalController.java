package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import domain.Festival;
import domain.Gebruiker;
import jakarta.validation.Valid;
import service.FestivalService;
import service.GebruikerService;
import service.InschrijvingService;
import service.StandhouderService;
import util.Categorie;
import util.Locatie;

@Controller
@RequestMapping("/festivals")
public class FestivalController {

	@Autowired
	private FestivalService festivalService;

	@Autowired
	private StandhouderService standhouderService;

	@Autowired
	private GebruikerService gebruikerService;

	@Autowired
	private InschrijvingService inschrijvingService;

	private void voegWaardenToe(Model model) {
		model.addAttribute("alleStandhouders", standhouderService.getAllStandhouders());
		model.addAttribute("alleLocaties", Locatie.values());
		model.addAttribute("alleCategorieen", Categorie.values());
	}

	@GetMapping()
	public String showHomeScreen(Model model) {

		model.addAttribute("festivals", festivalService.getAllSortedByDateAndTime());

		return "festivals";
	}

	@GetMapping("/{id}")
	public String displayEventDetails(@PathVariable("id") Long id, Model model, Authentication authentication) {

		Festival festival = festivalService.findById(id);
		model.addAttribute("festival", festival);

		if (authentication != null) {
			Gebruiker gebruiker = gebruikerService.findByUsername(authentication.getName());

			boolean isIngeschreven = festivalService.isIngeschreven(gebruiker, id);
			model.addAttribute("isIngeschreven", isIngeschreven);

			boolean heeftReviewGeschreven = festivalService.heeftReviewGeschreven(gebruiker, id);
			model.addAttribute("heeftGeenReviewGeschreven", !heeftReviewGeschreven);
		}

		return "festivalDetails";
	}

	@GetMapping("/create")
	public String createFestivalForm(Model model) {
		model.addAttribute("editing", false);
		model.addAttribute("festival", new Festival());
		voegWaardenToe(model);
		return "addOrEditFestival";
	}

	@GetMapping("/edit/{id}")
	public String editFestivalForm(@PathVariable Long id, Model model) {
		Festival festival = festivalService.findById(id);
		model.addAttribute("festival", festival);
		model.addAttribute("editing", true);
		voegWaardenToe(model);
		return "addOrEditFestival";
	}

	@PostMapping("/create")
	public String createFestival(@Valid @ModelAttribute("festival") Festival festival, BindingResult result,
			Model model) {
		if (result.hasErrors()) {
			voegWaardenToe(model);
			return "addOrEditFestival";
		}

		festivalService.save(festival);

		return "redirect:/festivals";
	}

	@PostMapping("/edit/{id}")
	public String editFestival(@PathVariable Long id, @Valid @ModelAttribute("festival") Festival festival,
			BindingResult result, Model model) {
		festival.setId(id);

		if (result.hasErrors()) {
			voegWaardenToe(model);
			return "addOrEditFestival";
		}

		festivalService.save(festival);

		return "redirect:/festivals/" + id;
	}

}
