package exceptions;

import java.io.Serial;

public class TicketLimietBereiktException extends RuntimeException {

	@Serial
	private static final long serialVersionUID = 1L;

	public TicketLimietBereiktException() {
		super("inschrijving.limit");
	}
}
