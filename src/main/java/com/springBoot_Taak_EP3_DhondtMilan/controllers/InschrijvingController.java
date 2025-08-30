package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import domain.Gebruiker;
import domain.Inschrijving;
import jakarta.validation.Valid;
import service.FestivalService;
import service.GebruikerService;
import service.InschrijvingService;

@Controller
@RequestMapping("/festivals/enlist")
public class InschrijvingController {

	@Autowired
	private InschrijvingService inschrijvingService;

	@Autowired
	private FestivalService festivalService;

	@Autowired
	private GebruikerService gebruikerService;

	@Autowired
	private MessageSource messageSource;

	@GetMapping("/{id}")
	public String showEnlist(@PathVariable Long id, Model model) {
		Inschrijving inschrijving = new Inschrijving();
		inschrijving.setFestival(festivalService.findById(id));
		model.addAttribute("inschrijving", inschrijving);
		model.addAttribute("festivalId", id);

		return "enlist";
	}

	@PostMapping("/{id}")
	public String schrijfIn(@PathVariable Long id, @Valid @ModelAttribute("inschrijving") Inschrijving inschrijving,
			BindingResult result, Model model, Authentication authentication, RedirectAttributes redirectAttributes) {

		Long gebruikerId = null;

		if (authentication != null) {
			Gebruiker gebruiker = gebruikerService.findByUsername(authentication.getName());
			inschrijving.setGebruiker(gebruiker);
			gebruikerId = gebruiker.getId();
		}

		if (result.hasErrors()) {
			model.addAttribute("festivalId", id);
			return "enlist";
		}

		inschrijvingService.saveInschrijving(id, inschrijving, gebruikerId);

		redirectAttributes.addFlashAttribute("successMessage", messageSource.getMessage("inschrijving.succes",
				new Object[] { inschrijving.getAantalTickets() }, LocaleContextHolder.getLocale()));

		return "redirect:/festivals/" + id;
	}

}
