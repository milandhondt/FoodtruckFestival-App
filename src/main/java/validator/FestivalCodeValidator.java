package validator;

import domain.Festival;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FestivalCodeValidator implements ConstraintValidator<FestivalCodeConstraint, Festival> {

	@Override
	public boolean isValid(Festival festival, ConstraintValidatorContext context) {
		if (festival == null || festival.getFestivalCode1() == null || festival.getFestivalCode1().isEmpty()
				|| festival.getFestivalCode2() == null || festival.getFestivalCode2().isEmpty())
			return true;

		boolean geldig = true;

		try {
			int code1 = Integer.parseInt(festival.getFestivalCode1());
			int code2 = Integer.parseInt(festival.getFestivalCode2());

			if (code1 <= 0 || code1 % 2 != 0) {
				context.buildConstraintViolationWithTemplate("{festival.code1.even.en.positief}")
						.addPropertyNode("festivalCode1").addConstraintViolation();
				geldig = false;
			}

			if (code2 % 3 != 0) {
				context.buildConstraintViolationWithTemplate("{festival.code2.deelbaar.door.3}")
						.addPropertyNode("festivalCode2").addConstraintViolation();
				geldig = false;
			}

			if (Math.abs(code1 - code2) >= 300) {
				context.buildConstraintViolationWithTemplate("{festival.codes.verschil}").addConstraintViolation();
				geldig = false;
			}

		} catch (NumberFormatException e) {
			context.buildConstraintViolationWithTemplate("{festival.codes.numeriek}").addConstraintViolation();
			geldig = false;
		}

		return geldig;
	}
}
