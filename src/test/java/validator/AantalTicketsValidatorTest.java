package validator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import domain.Festival;
import domain.Inschrijving;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

public class AantalTicketsValidatorTest {

	private static ValidatorFactory validatorFactory;
	private static Validator validator;

	@BeforeAll
	public static void setupValidator() {
		validatorFactory = Validation.buildDefaultValidatorFactory();
		validator = validatorFactory.getValidator();
	}

	@AfterAll
	public static void close() {
		validatorFactory.close();
	}

	@Test
	public void testValidAantalTickets() {
		Festival festival = new Festival();
		festival.setBeschikbareTickets(30);

		Inschrijving inschrijving = new Inschrijving();
		inschrijving.setFestival(festival);
		inschrijving.setAantalTickets(20);

		Set<ConstraintViolation<Inschrijving>> violations = validator.validate(inschrijving);

		assertTrue(violations.isEmpty());
	}

	@Test
	public void testInvalidAantalTickets() {
		Festival festival = new Festival();
		festival.setBeschikbareTickets(20);

		Inschrijving inschrijving = new Inschrijving();
		inschrijving.setFestival(festival);
		inschrijving.setAantalTickets(25);

		Set<ConstraintViolation<Inschrijving>> violations = validator.validate(inschrijving);

		assertFalse(violations.isEmpty());

		boolean correctViolation = violations.stream()
				.anyMatch(v -> v.getPropertyPath().toString().equals("aantalTickets")
						&& v.getMessage().contains("Niet genoeg tickets beschikbaar"));
		assertTrue(correctViolation);
	}
}
