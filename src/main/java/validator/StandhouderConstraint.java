package validator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = StandhouderValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface StandhouderConstraint {
	String message() default "Elke standhouder mag maar 1 keer voorkomen!";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}
