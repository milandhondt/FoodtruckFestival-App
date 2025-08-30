package exceptions;

import java.io.Serial;

public class CategorieOngeldigException extends RuntimeException {
	@Serial
	private static final long serialVersionUID = 1L;

	public CategorieOngeldigException() {
		super("categorie.ongeldig");
	}
}
