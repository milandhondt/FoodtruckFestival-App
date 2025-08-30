package domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

class StandhouderTest {

	@Test
	void testNoArgsConstructorEnSettersGetters() {
		Standhouder s = new Standhouder();

		s.setId(1L);
		s.setNaam("Test Standhouder");

		assertEquals(1L, s.getId());
		assertEquals("Test Standhouder", s.getNaam());

		assertNotNull(s.getFestivals());
		assertTrue(s.getFestivals().isEmpty());

		Festival f1 = new Festival();
		f1.setId(100L);

		s.getFestivals().add(f1);
		assertEquals(1, s.getFestivals().size());
		assertEquals(f1, s.getFestivals().get(0));
	}

	@Test
	void testAllArgsConstructor() {
		Festival f1 = new Festival();
		Festival f2 = new Festival();
		List<Festival> festivalList = List.of(f1, f2);

		Standhouder s = new Standhouder(2L, "Naam AllArgs", festivalList);

		assertEquals(2L, s.getId());
		assertEquals("Naam AllArgs", s.getNaam());
		assertEquals(festivalList, s.getFestivals());
	}

	@Test
	void testConstructorMetNaam() {
		Standhouder s = new Standhouder("Naam Enkel");

		assertNull(s.getId());
		assertEquals("Naam Enkel", s.getNaam());
		assertNotNull(s.getFestivals());
		assertTrue(s.getFestivals().isEmpty());
	}
}
