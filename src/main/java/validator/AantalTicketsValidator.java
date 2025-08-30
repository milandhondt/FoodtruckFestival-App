package validator;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import domain.Festival;
import domain.Inschrijving;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import service.InschrijvingService;

@Component
public class AantalTicketsValidator implements ConstraintValidator<AantalTicketsConstraint, Inschrijving> {

	@Autowired
	private InschrijvingService inschrijvingService;

	@Override
	public boolean isValid(Inschrijving inschrijving, ConstraintValidatorContext context) {
		if (inschrijving == null || inschrijving.getFestival() == null) {
			return true;
		}

		Festival festival = inschrijving.getFestival();
		int aantal = inschrijving.getAantalTickets();
		int beschikbare = festival.getBeschikbareTickets();

		if (aantal > beschikbare) {
			context.disableDefaultConstraintViolation();
			context.buildConstraintViolationWithTemplate(
					"Niet genoeg tickets beschikbaar. Er zijn nog maar " + beschikbare + " tickets over.")
					.addPropertyNode("aantalTickets").addConstraintViolation();
			return false;
		}

		return true;
	}
}