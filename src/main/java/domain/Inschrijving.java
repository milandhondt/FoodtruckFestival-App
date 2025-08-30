package domain;

import java.io.Serial;
import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import validator.AantalTicketsConstraint;

@Entity
@Getter
@Setter
@Table(name = "inschrijvingen")
@NoArgsConstructor
@AllArgsConstructor
@AantalTicketsConstraint
public class Inschrijving implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	public static final int MAX_TICKETS_PER_USER = 100;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Min(value = 1, message = "{inschrijving.aantal.min}")
	@Max(value = 30, message = "{inschrijving.aantal.max}")
	private int aantalTickets;

	@ManyToOne
	private Festival festival;

	@ManyToOne
	private Gebruiker gebruiker;

	public Inschrijving(int aantalTickets, Festival festival, Gebruiker gebruiker) {
		this.aantalTickets = aantalTickets;
		this.festival = festival;
		this.gebruiker = gebruiker;
	}
}
