package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReviewTest {

	@Test
	void testNoArgsConstructorAndSettersGetters() {
		Review review = new Review();

		review.setId(1L);
		review.setScore(8);
		review.setBeschrijving("Leuk festival");

		Festival festival = new Festival();
		festival.setId(100L);
		review.setFestival(festival);

		Gebruiker gebruiker = new Gebruiker();
		gebruiker.setId(200L);
		review.setGebruiker(gebruiker);

		assertEquals(1L, review.getId());
		assertEquals(8, review.getScore());
		assertEquals("Leuk festival", review.getBeschrijving());
		assertEquals(100L, review.getFestival().getId());
		assertEquals(200L, review.getGebruiker().getId());
	}

	@Test
	void testAllArgsConstructor() {
		Festival festival = new Festival();
		festival.setId(10L);

		Gebruiker gebruiker = new Gebruiker();
		gebruiker.setId(20L);

		Review review = new Review(1L, 9, "Geweldig!", festival, gebruiker);

		assertEquals(1L, review.getId());
		assertEquals(9, review.getScore());
		assertEquals("Geweldig!", review.getBeschrijving());
		assertEquals(10L, review.getFestival().getId());
		assertEquals(20L, review.getGebruiker().getId());
	}

	@Test
	void testCustomConstructor() {
		Festival festival = new Festival();
		Gebruiker gebruiker = new Gebruiker();

		Review review = new Review(7, "Lekker eten", festival, gebruiker);

		assertEquals(7, review.getScore());
		assertEquals("Lekker eten", review.getBeschrijving());
		assertEquals(festival, review.getFestival());
		assertEquals(gebruiker, review.getGebruiker());
	}
}
