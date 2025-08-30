package com.springBoot_Taak_EP3_DhondtMilan.advice;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import domain.Gebruiker;
import jakarta.validation.ConstraintViolationException;
import service.GebruikerService;

@ControllerAdvice
public class GlobalControllerAdvice {

	@Autowired
	GebruikerService gebruikerService;

	@ModelAttribute
	public void addAttributes(Model model, Principal principal, Authentication authentication) {
		model.addAttribute("isAuthenticated", false);
		if (principal != null && authentication != null) {
			String userRole = authentication.getAuthorities().stream().map(GrantedAuthority::getAuthority).findFirst()
					.orElse("ROLE_USER");

			userRole = userRole.substring(5);

			Gebruiker gebruiker = gebruikerService.findByUsername(authentication.getName());
			if (gebruiker != null) {
				model.addAttribute("role", userRole);
				model.addAttribute("name", authentication.getName());
				model.addAttribute("isAuthenticated", true);
			}
		}
	}

	@ExceptionHandler(ConstraintViolationException.class)
	public String handleConstraintViolation(ConstraintViolationException ex, RedirectAttributes redirectAttributes) {

		StringBuilder sb = new StringBuilder();
		ex.getConstraintViolations().forEach(v -> sb.append(v.getMessage()).append(" "));
		redirectAttributes.addFlashAttribute("errorMessage", sb.toString());

		return "redirect:/festivals";
	}

}