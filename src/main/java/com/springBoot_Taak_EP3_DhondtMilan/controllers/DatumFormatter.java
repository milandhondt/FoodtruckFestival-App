package com.springBoot_Taak_EP3_DhondtMilan.controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.format.Formatter;
import org.springframework.stereotype.Component;

@Component
public class DatumFormatter implements Formatter<LocalDate> {

	@Autowired
	private MessageSource messageSource;

	@Override
	public String print(LocalDate object, Locale locale) {
		return object.format(formatter(locale));
	}

	@Override
	public LocalDate parse(String text, Locale locale) {
		return LocalDate.parse(text, formatter(locale));
	}

	private DateTimeFormatter formatter(Locale locale) {
		return DateTimeFormatter.ofPattern(messageSource.getMessage("date.format.pattern", null, locale), locale);
	}
}