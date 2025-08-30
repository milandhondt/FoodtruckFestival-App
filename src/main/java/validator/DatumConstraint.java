package validator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DatumValidator.class)
@Documented
public @interface DatumConstraint {
	String message() default "Festival moet tuseen {startDate} en {endDate} liggen!";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};

	String startDate();

	String endDate();
}