package validator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = AantalTicketsValidator.class)
@Documented
public @interface AantalTicketsConstraint {

	String message() default "Ongeldig aantal tickets";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}
