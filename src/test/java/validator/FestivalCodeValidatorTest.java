package validator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import domain.Festival;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder;
import jakarta.validation.ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext;

class FestivalCodeValidatorTest {

	private FestivalCodeValidator validator;
	private ConstraintValidatorContext context;

	@BeforeEach
	void setUp() {
		validator = new FestivalCodeValidator();
		context = mock(ConstraintValidatorContext.class);

		ConstraintViolationBuilder violationBuilder = mock(ConstraintViolationBuilder.class);
		NodeBuilderCustomizableContext nodeBuilderContext = mock(NodeBuilderCustomizableContext.class);

		when(context.buildConstraintViolationWithTemplate(anyString())).thenReturn(violationBuilder);
		when(violationBuilder.addPropertyNode(anyString())).thenReturn(nodeBuilderContext);
	}

	private Festival festival(String code1, String code2) {
		Festival f = new Festival();
		f.setFestivalCode1(code1);
		f.setFestivalCode2(code2);
		return f;
	}

	@Test
	void geldigFestival() {
		Festival f = festival("4", "6");
		assertTrue(validator.isValid(f, context));
	}

	@Test
	void ongeldigCode1Oneven() {
		Festival f = festival("5", "6");
		assertFalse(validator.isValid(f, context));
		verify(context).buildConstraintViolationWithTemplate("{festival.code1.even.en.positief}");
	}

	@Test
	void ongeldigCode1Negatief() {
		Festival f = festival("-4", "6");
		assertFalse(validator.isValid(f, context));
		verify(context).buildConstraintViolationWithTemplate("{festival.code1.even.en.positief}");
	}

	@Test
	void ongeldigCode2NietDeelbaarDoor3() {
		Festival f = festival("4", "5");
		assertFalse(validator.isValid(f, context));
		verify(context).buildConstraintViolationWithTemplate("{festival.code2.deelbaar.door.3}");
	}

	@Test
	void verschilTeGroot() {
		Festival f = festival("4", "304");
		assertFalse(validator.isValid(f, context));
		verify(context).buildConstraintViolationWithTemplate("{festival.codes.verschil}");
	}

	@Test
	void nietNumeriek() {
		Festival f = festival("abc", "6");
		assertFalse(validator.isValid(f, context));
		verify(context).buildConstraintViolationWithTemplate("{festival.codes.numeriek}");
	}

	@Test
	void nullOfLeegIsGeldig() {
		assertTrue(validator.isValid(null, context));
		assertTrue(validator.isValid(festival(null, "6"), context));
		assertTrue(validator.isValid(festival("", "6"), context));
		assertTrue(validator.isValid(festival("4", null), context));
		assertTrue(validator.isValid(festival("4", ""), context));
	}
}
