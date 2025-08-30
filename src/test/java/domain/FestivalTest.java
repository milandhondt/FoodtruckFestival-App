package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import util.Categorie;
import util.Locatie;

class FestivalTest {

	private static Validator validator;

	@BeforeAll
	static void setupValidator() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	private Festival createValidFestival() {
		return new Festival("ABC Festival", LocalDate.of(2025, 8, 15), LocalTime.of(18, 0), "4", "6", 100, 20.00,
				Locatie.BRUSSEL, Categorie.BARBECUE, new ArrayList<>());
	}

	@Test
	void testValidFestival() {
		Festival festival = createValidFestival();

		Set<ConstraintViolation<Festival>> violations = validator.validate(festival);
		assertTrue(violations.isEmpty(), "Er mogen geen validatiefouten zijn bij een valide Festival");
	}

	@Test
	void testNaamOngeldig() {
		Festival festival = createValidFestival();
		festival.setNaam("12InvalidName");

		Set<ConstraintViolation<Festival>> violations = validator.validate(festival);
		assertFalse(violations.isEmpty());
		assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("naam")));
	}

	@Test
	void testDatumNull() {
		Festival festival = createValidFestival();
		festival.setDatum(null);

		Set<ConstraintViolation<Festival>> violations = validator.validate(festival);
		assertFalse(violations.isEmpty());
		assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("datum")));
	}

	@Test
	void testHeeftPlaatsGevonden() {
		Festival festival = createValidFestival();

		festival.setDatum(LocalDate.now().minusDays(1));
		festival.setTijd(LocalTime.of(10, 0));
		assertTrue(festival.heeftPlaatsGevonden());

		festival.setDatum(LocalDate.now().plusDays(1));
		assertFalse(festival.heeftPlaatsGevonden());

		festival.setDatum(LocalDate.now());
		festival.setTijd(LocalTime.now().minusHours(1));
		assertTrue(festival.heeftPlaatsGevonden());

		festival.setTijd(LocalTime.now().plusHours(1));
		assertFalse(festival.heeftPlaatsGevonden());
	}

	@Test
	void testHeeftBeschikbareTickets() {
		Festival festival = createValidFestival();
		festival.setBeschikbareTickets(10);
		assertTrue(festival.heeftBeschikbareTickets());

		festival.setBeschikbareTickets(0);
		assertFalse(festival.heeftBeschikbareTickets());

		festival.setBeschikbareTickets(-1);
		assertFalse(festival.heeftBeschikbareTickets());
	}

	@Test
	void testLigtBinnenPeriode() {
		Festival festival = createValidFestival();

		festival.setDatum(LocalDate.of(2025, 7, 1));
		assertTrue(festival.ligtBinnenPeriode());

		festival.setDatum(LocalDate.of(2025, 9, 30));
		assertTrue(festival.ligtBinnenPeriode());

		festival.setDatum(LocalDate.of(2025, 6, 30));
		assertFalse(festival.ligtBinnenPeriode());

		festival.setDatum(LocalDate.of(2025, 10, 1));
		assertFalse(festival.ligtBinnenPeriode());

		festival.setDatum(null);
		assertFalse(festival.ligtBinnenPeriode());
	}

	@Test
	void testConstructorsAndGettersSetters() {
		Festival festival = new Festival();

		festival.setNaam("TestFestival");
		assertEquals("TestFestival", festival.getNaam());

		LocalDate datum = LocalDate.of(2025, 8, 15);
		festival.setDatum(datum);
		assertEquals(datum, festival.getDatum());

		LocalTime tijd = LocalTime.of(20, 0);
		festival.setTijd(tijd);
		assertEquals(tijd, festival.getTijd());

		festival.setFestivalCode1("4");
		festival.setFestivalCode2("6");
		assertEquals("4", festival.getFestivalCode1());
		assertEquals("6", festival.getFestivalCode2());

		festival.setBeschikbareTickets(100);
		assertEquals(100, festival.getBeschikbareTickets());

		festival.setPrijs(15.50);
		assertEquals(15.50, festival.getPrijs());

		festival.setLocatie(Locatie.ANTWERPEN);
		assertEquals(Locatie.ANTWERPEN, festival.getLocatie());

		festival.setCategorie(Categorie.ITALIAANS);
		assertEquals(Categorie.ITALIAANS, festival.getCategorie());

		festival.setStandhouders(new ArrayList<>());
		assertNotNull(festival.getStandhouders());
		assertTrue(festival.getStandhouders().isEmpty());

		festival.setInschrijvingen(Collections.emptyList());
		assertNotNull(festival.getInschrijvingen());

		festival.setReviews(Collections.emptyList());
		assertNotNull(festival.getReviews());
	}
}
