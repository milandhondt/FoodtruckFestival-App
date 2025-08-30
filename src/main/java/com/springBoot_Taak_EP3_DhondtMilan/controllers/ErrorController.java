package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/error")
public class ErrorController implements org.springframework.boot.web.servlet.error.ErrorController {

	@GetMapping
	public String handleError(HttpServletRequest request, Model model) {
		Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
		Object exception = request.getAttribute(RequestDispatcher.ERROR_EXCEPTION);

		if (status != null) {
			Integer statusCode = Integer.valueOf(status.toString());
			System.out.println(statusCode);

			if (statusCode == 404) {
				return "404Pagina";
			}

			if (statusCode == 403) {
				return "403Pagina";
			}
		}

		if (exception instanceof Exception ex) {
			String message = ex.getMessage();
			if (message != null && !message.trim().isEmpty()) {
				model.addAttribute("errorMessage", message);
			}
		}

		return "error";
	}
}