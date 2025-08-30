package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import util.Role;

class GebruikerTest {

	@Test
	void testNoArgsConstructorEnSettersGetters() {
		Gebruiker gebruiker = new Gebruiker();

		gebruiker.setId(1L);
		gebruiker.setUsername("testuser");
		gebruiker.setPassword("secret");
		gebruiker.setRole(Role.USER);

		assertEquals(1L, gebruiker.getId());
		assertEquals("testuser", gebruiker.getUsername());
		assertEquals("secret", gebruiker.getPassword());
		assertEquals(Role.USER, gebruiker.getRole());

		assertNotNull(gebruiker.getInschrijvingen());
		assertTrue(gebruiker.getInschrijvingen().isEmpty());

		assertNotNull(gebruiker.getReviews());
		assertTrue(gebruiker.getReviews().isEmpty());

		Inschrijving inschrijving = new Inschrijving();
		gebruiker.getInschrijvingen().add(inschrijving);
		assertEquals(1, gebruiker.getInschrijvingen().size());

		Review review = new Review();
		gebruiker.getReviews().add(review);
		assertEquals(1, gebruiker.getReviews().size());
	}

	@Test
	void testAllArgsConstructor() {
		List<Inschrijving> inschrijvingen = List.of(new Inschrijving());
		List<Review> reviews = List.of(new Review());

		Gebruiker gebruiker = new Gebruiker(1L, "userAllArgs", "passAllArgs", Role.ADMIN, inschrijvingen, reviews);

		assertEquals(1L, gebruiker.getId());
		assertEquals("userAllArgs", gebruiker.getUsername());
		assertEquals("passAllArgs", gebruiker.getPassword());
		assertEquals(Role.ADMIN, gebruiker.getRole());
		assertEquals(inschrijvingen, gebruiker.getInschrijvingen());
		assertEquals(reviews, gebruiker.getReviews());
	}

	@Test
	void testCustomConstructorRoleUsernamePassword() {
		Gebruiker gebruiker = new Gebruiker(Role.USER, "userCustom", "passCustom");

		assertNull(gebruiker.getId());
		assertEquals(Role.USER, gebruiker.getRole());
		assertEquals("userCustom", gebruiker.getUsername());
		assertEquals("passCustom", gebruiker.getPassword());

		assertNotNull(gebruiker.getInschrijvingen());
		assertTrue(gebruiker.getInschrijvingen().isEmpty());
		assertNotNull(gebruiker.getReviews());
		assertTrue(gebruiker.getReviews().isEmpty());
	}
}
