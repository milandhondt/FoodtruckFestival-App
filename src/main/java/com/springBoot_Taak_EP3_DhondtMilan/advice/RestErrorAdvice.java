package com.springBoot_Taak_EP3_DhondtMilan.advice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import exceptions.CategorieOngeldigException;
import exceptions.FestivalNotFoundException;

@RestControllerAdvice
public class RestErrorAdvice {

	@Autowired
	private MessageSource messageSource;

	@ResponseBody
	@ExceptionHandler
	@ResponseStatus(HttpStatus.NOT_FOUND)
	String FestivalNotFound(FestivalNotFoundException ex) {
		return messageSource.getMessage(ex.getMessage(), null, LocaleContextHolder.getLocale());
	}

	@ResponseBody
	@ExceptionHandler(CategorieOngeldigException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	String OngeldigeCategorie(CategorieOngeldigException ex) {
		return "Invalid category!";
	}

}
