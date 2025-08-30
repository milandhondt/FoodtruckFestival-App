package exceptions;

import java.io.Serial;

public class FestivalNotFoundException extends RuntimeException {
	@Serial
	private static final long serialVersionUID = 1L;

	public FestivalNotFoundException() {
		super("festival.notfound");
	}
}
