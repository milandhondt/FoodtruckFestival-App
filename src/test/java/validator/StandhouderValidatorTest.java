package validator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import domain.Festival;
import domain.Standhouder;
import jakarta.validation.ConstraintValidatorContext;

class StandhouderValidatorTest {

	private StandhouderValidator validator;
	private ConstraintValidatorContext context;

	@BeforeEach
	void setUp() {
		validator = new StandhouderValidator();
		context = mock(ConstraintValidatorContext.class);
	}

	private Festival createFestivalWithStandhouders(Standhouder... standhouders) {
		Festival festival = new Festival();
		if (standhouders != null) {
			festival.setStandhouders(Arrays.asList(standhouders));
		} else {
			festival.setStandhouders(null);
		}
		return festival;
	}

	private Standhouder standhouderWithId(Long id) {
		Standhouder s = new Standhouder();
		s.setId(id);
		return s;
	}

	@Test
	void geldig_alsGeenStandhouders() {
		Festival f1 = createFestivalWithStandhouders();
		assertTrue(validator.isValid(f1, context));

		Festival f2 = createFestivalWithStandhouders((Standhouder[]) null);
		assertTrue(validator.isValid(f2, context));
	}

	@Test
	void geldig_alsUniekeStandhouders() {
		Standhouder s1 = standhouderWithId(1L);
		Standhouder s2 = standhouderWithId(2L);
		Festival f = createFestivalWithStandhouders(s1, s2);

		assertTrue(validator.isValid(f, context));
	}

	@Test
	void ongeldig_alsDubbeleStandhouder() {
		Standhouder s1 = standhouderWithId(1L);
		Standhouder s2 = standhouderWithId(1L);

		Festival f = createFestivalWithStandhouders(s1, s2);

		assertFalse(validator.isValid(f, context));
	}

	@Test
	void geldig_alsStandhouderNull() {
		Festival f = createFestivalWithStandhouders(standhouderWithId(1L), null);
		assertTrue(validator.isValid(f, context));
	}
}
