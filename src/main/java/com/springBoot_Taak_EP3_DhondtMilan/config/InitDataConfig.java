package com.springBoot_Taak_EP3_DhondtMilan.config;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import domain.Festival;
import domain.Gebruiker;
import domain.Inschrijving;
import domain.Review;
import domain.Standhouder;
import repository.FestivalRepository;
import repository.GebruikerRepository;
import repository.InschrijvingRepository;
import repository.ReviewRepository;
import repository.StandhouderRepository;
import util.Categorie;
import util.Locatie;
import util.Role;

@Component
public class InitDataConfig implements CommandLineRunner {

	@Autowired
	private FestivalRepository festivalRepository;

	@Autowired
	private GebruikerRepository gebruikerRepository;

	@Autowired
	private ReviewRepository reviewRepository;

	@Autowired
	private InschrijvingRepository inschrijvingRepository;

	@Autowired
	private StandhouderRepository standhouderRepository;

	private PasswordEncoder encoder = new BCryptPasswordEncoder();

	private List<Standhouder> standhouders = new ArrayList<>();
	private List<Gebruiker> gebruikers = new ArrayList<>();
	private List<Festival> festivals = new ArrayList<>();

	@Override
	public void run(String... args) throws Exception {
		seedStandhouders();
		seedUsers();
		seedFestivals();
		seedReviews();
		seedInschrijving();
	}

	private void seedInschrijving() {
		Gebruiker gebruiker = gebruikers.get(0);
		Festival festival = festivals.get(5);

		inschrijvingRepository.save(new Inschrijving(2, festival, gebruiker));
	}

	private void seedStandhouders() {
		standhouders = List.of(new Standhouder("Pasta Paradise"), new Standhouder("BBQ Brothers"),
				new Standhouder("Vegan Vibes"), new Standhouder("Sweet Treats"));

		standhouderRepository.saveAll(standhouders);
	}

	private void seedUsers() {
		gebruikers.add(new Gebruiker(Role.USER, "regular", encoder.encode("password")));
		gebruikers.add(new Gebruiker(Role.USER, "regular2", encoder.encode("password")));
		gebruikers.add(new Gebruiker(Role.ADMIN, "admin", encoder.encode("password")));

		gebruikerRepository.saveAll(gebruikers);
	}

	private void seedFestivals() {
		festivals.add(new Festival("Smulmarkt Gent", LocalDate.of(2025, 9, 15), LocalTime.of(14, 0), "100", "120", 150,
				25.50, Locatie.GENT, Categorie.VEGAN, List.of(standhouders.get(0), standhouders.get(2))));

		festivals.add(new Festival("Pleinfeest Antwerpen", LocalDate.of(2025, 8, 10), LocalTime.of(16, 0), "200", "174",
				200, 30.00, Locatie.ANTWERPEN, Categorie.BARBECUE, List.of(standhouders.get(1), standhouders.get(3))));

		festivals.add(new Festival("Dorpsfeest Brussel", LocalDate.of(2025, 9, 3), LocalTime.of(19, 0), "160", "129",
				180, 20.00, Locatie.BRUSSEL, Categorie.ITALIAANS,
				List.of(standhouders.get(1), standhouders.get(2), standhouders.get(3))));

		festivals.add(new Festival("Rommelmarkt Brugge", LocalDate.of(2025, 9, 3), LocalTime.of(11, 0), "222", "66",
				100, 11.00, Locatie.BRUGGE, Categorie.MEXICAANS, List.of(standhouders.get(0))));

		festivals.add(new Festival("Ikheb al plaatsgevonden", LocalDate.of(2025, 8, 1), LocalTime.of(16, 0), "144",
				"120", 125, 15.00, Locatie.GENT, Categorie.SPAANS, List.of(standhouders.get(2), standhouders.get(3))));

		festivals.add(new Festival("PlaatsgevondenEnIngeschreven", LocalDate.of(2025, 8, 2), LocalTime.of(16, 0), "144",
				"120", 125, 15.00, Locatie.ANTWERPEN, Categorie.BARBECUE,
				List.of(standhouders.get(2), standhouders.get(3))));

		festivals.add(new Festival("Ikheb 50 tickets!", LocalDate.of(2025, 8, 30), LocalTime.of(17, 0), "144", "120",
				50, 15.00, Locatie.GENT, Categorie.SPAANS, List.of(standhouders.get(2), standhouders.get(3))));

		festivalRepository.saveAll(festivals);
	}

	private void seedReviews() {
		List<Review> reviews = new ArrayList<>();

		reviews.add(new Review(5, "Top sfeer en lekker eten!", festivals.get(0), gebruikers.get(0)));
		reviews.add(new Review(4, "Gezellig met veel keuze.", festivals.get(0), gebruikers.get(1)));
		reviews.add(new Review(3, "Iets te druk naar mijn smaak.", festivals.get(0), gebruikers.get(0)));
		reviews.add(new Review(5, "Perfecte locatie en aanbod!", festivals.get(0), gebruikers.get(1)));
		reviews.add(new Review(4, "Goeie vibes, wel wat lange wachtrijen.", festivals.get(0), gebruikers.get(0)));

		reviews.add(new Review(4, "Heerlijk maar iets te druk", festivals.get(1), gebruikers.get(0)));
		reviews.add(new Review(5, "De BBQ was fantastisch!", festivals.get(1), gebruikers.get(1)));
		reviews.add(new Review(3, "Leuk concept, mag meer zitplaatsen hebben.", festivals.get(1), gebruikers.get(0)));
		reviews.add(new Review(4, "Fijne sfeer en goede organisatie.", festivals.get(1), gebruikers.get(1)));
		reviews.add(new Review(5, "Topavond gehad met vrienden!", festivals.get(1), gebruikers.get(0)));

		reviews.add(new Review(3, "Het weer zat niet mee, maar was wel lekker.", festivals.get(2), gebruikers.get(0)));
		reviews.add(new Review(5, "Italiaans eten op z'n best!", festivals.get(2), gebruikers.get(1)));
		reviews.add(new Review(4, "Goeie muziek erbij maakte het af.", festivals.get(2), gebruikers.get(0)));
		reviews.add(new Review(2, "Te weinig vegetarische opties.", festivals.get(2), gebruikers.get(1)));
		reviews.add(
				new Review(5, "Geweldig concept en vriendelijke standhouders.", festivals.get(2), gebruikers.get(0)));

		reviews.add(new Review(4, "Kleinschalig maar gezellig!", festivals.get(3), gebruikers.get(1)));
		reviews.add(new Review(5, "Verrassend goed aanbod.", festivals.get(3), gebruikers.get(0)));
		reviews.add(new Review(3, "Eten was oké, sfeer super.", festivals.get(3), gebruikers.get(1)));
		reviews.add(new Review(4, "Leuke combinatie van markt en foodtrucks.", festivals.get(3), gebruikers.get(0)));
		reviews.add(new Review(5, "Kom zeker volgend jaar terug!", festivals.get(3), gebruikers.get(1)));

		reviewRepository.saveAll(reviews);
	}

}