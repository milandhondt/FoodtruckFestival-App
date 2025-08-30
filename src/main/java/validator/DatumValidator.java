package validator;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;

import com.springBoot_Taak_EP3_DhondtMilan.controllers.DatumFormatter;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.Getter;

@Getter
public class DatumValidator implements ConstraintValidator<DatumConstraint, LocalDate> {
	private LocalDate startdatum;
	private LocalDate einddatum;

	@Autowired
	private MessageSource messageSource;

	@Autowired
	private DatumFormatter datumFormatter;

	@Override
	public void initialize(DatumConstraint constraintAnnotation) {
		this.startdatum = LocalDate.parse(constraintAnnotation.startDate());
		this.einddatum = LocalDate.parse(constraintAnnotation.endDate());
	}

	@Override
	public boolean isValid(LocalDate date, ConstraintValidatorContext context) {
		if (date == null) {
			return true;
		}
		boolean isValid = !date.isBefore(startdatum) && !date.isAfter(einddatum);
		if (!isValid) {
			context.disableDefaultConstraintViolation();
			String formattedStartDate = datumFormatter.print(startdatum, LocaleContextHolder.getLocale());
			String formattedEndDate = datumFormatter.print(einddatum, LocaleContextHolder.getLocale());

			String errorMessage = messageSource.getMessage("festival.datum.ongeldig",
					new Object[] { formattedStartDate, formattedEndDate }, LocaleContextHolder.getLocale());
			context.buildConstraintViolationWithTemplate(errorMessage).addConstraintViolation();
			return false;
		}
		return true;
	}
}