package validator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import domain.Festival;
import domain.Standhouder;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class StandhouderValidator implements ConstraintValidator<StandhouderConstraint, Festival> {

	@Override
	public boolean isValid(Festival festival, ConstraintValidatorContext context) {

		List<Standhouder> standhouders = festival.getStandhouders();

		if (standhouders == null || standhouders.isEmpty()) {
			return true;
		}

		Set<Long> ids = new HashSet<>();
		for (Standhouder s : standhouders) {
			if (s != null && !ids.add(s.getId())) {
				return false;
			}
		}

		return true;
	}

}
