package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class InschrijvingTest {

	private static Validator validator;

	@BeforeAll
	static void setupValidator() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	@Test
	void testGeldigAantalTickets() {
		Festival festival = new Festival();
		festival.setId(1L);
		festival.setBeschikbareTickets(50);

		Gebruiker gebruiker = new Gebruiker();
		gebruiker.setId(10L);
		gebruiker.setUsername("testuser");

		Inschrijving inschrijving = new Inschrijving(10, festival, gebruiker);

		Set<ConstraintViolation<Inschrijving>> violations = validator.validate(inschrijving);

		assertTrue(violations.isEmpty(), "Er mogen geen validatiefouten zijn bij geldig aantalTickets");
	}

	@Test
	void testAantalTicketsTeLaag() {
		Inschrijving inschrijving = new Inschrijving(0, new Festival(), new Gebruiker());
		Set<ConstraintViolation<Inschrijving>> violations = validator.validate(inschrijving);
		assertFalse(violations.isEmpty(), "Aantal tickets moet minimaal 1 zijn");
		assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("inschrijving.aantal.min")));
	}

	@Test
	void testAantalTicketsTeHoog() {
		Inschrijving inschrijving = new Inschrijving(31, new Festival(), new Gebruiker());
		Set<ConstraintViolation<Inschrijving>> violations = validator.validate(inschrijving);
		assertFalse(violations.isEmpty(), "Aantal tickets mag maximaal 30 zijn");
		assertTrue(violations.stream().anyMatch(v -> v.getMessage().contains("inschrijving.aantal.max")));
	}

	@Test
	void testGettersSettersEnConstructors() {
		Festival festival = new Festival();
		Gebruiker gebruiker = new Gebruiker();

		Inschrijving inschrijving = new Inschrijving();
		inschrijving.setId(100L);
		inschrijving.setAantalTickets(5);
		inschrijving.setFestival(festival);
		inschrijving.setGebruiker(gebruiker);

		assertEquals(100L, inschrijving.getId());
		assertEquals(5, inschrijving.getAantalTickets());
		assertEquals(festival, inschrijving.getFestival());
		assertEquals(gebruiker, inschrijving.getGebruiker());

		Inschrijving i2 = new Inschrijving(200L, 15, festival, gebruiker);
		assertEquals(200L, i2.getId());
		assertEquals(15, i2.getAantalTickets());
		assertEquals(festival, i2.getFestival());
		assertEquals(gebruiker, i2.getGebruiker());

		Inschrijving i3 = new Inschrijving(7, festival, gebruiker);
		assertEquals(7, i3.getAantalTickets());
		assertEquals(festival, i3.getFestival());
		assertEquals(gebruiker, i3.getGebruiker());
	}
}
