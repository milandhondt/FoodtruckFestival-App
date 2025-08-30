package com.springBoot_Taak_EP3_DhondtMilan;

import java.util.Locale;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import com.springBoot_Taak_EP3_DhondtMilan.controllers.DatumFormatter;
import com.springBoot_Taak_EP3_DhondtMilan.controllers.TijdFormatter;

import perform.PerformRest;
import service.FestivalService;
import service.FestivalServiceImpl;
import service.GebruikerDetailsService;
import service.GebruikerService;
import service.GebruikerServiceImpl;
import service.InschrijvingService;
import service.InschrijvingServiceImpl;
import service.ReviewService;
import service.ReviewServiceImpl;
import service.StandhouderService;
import service.StandhouderServiceImpl;

@SpringBootApplication
@EnableJpaRepositories("repository")
@EntityScan("domain")
public class TaakEp3DhondtMilanApplication implements WebMvcConfigurer {

	public static void main(String[] args) {
		SpringApplication.run(TaakEp3DhondtMilanApplication.class, args);
		try {
			new PerformRest();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Bean
	GebruikerDetailsService gebruikerDetailsService() {
		return new GebruikerDetailsService();
	}

	@Bean
	GebruikerService gebruikerService() {
		return new GebruikerServiceImpl();
	}

	@Bean
	FestivalService festivalService() {
		return new FestivalServiceImpl();
	}

	@Bean
	StandhouderService standhouderService() {
		return new StandhouderServiceImpl();
	}

	@Bean
	ReviewService reviewService() {
		return new ReviewServiceImpl();
	}

	@Bean
	InschrijvingService inschrijvingService() {
		return new InschrijvingServiceImpl();
	}

	@Bean
	TijdFormatter tijdFormatter() {
		return new TijdFormatter();
	}

	@Bean
	DatumFormatter datumFormatter() {
		return new DatumFormatter();
	}

	@Bean
	LocaleResolver localeResolver() {
		SessionLocaleResolver slr = new SessionLocaleResolver();
		slr.setDefaultLocale(Locale.ENGLISH);
		return slr;
	}
}
