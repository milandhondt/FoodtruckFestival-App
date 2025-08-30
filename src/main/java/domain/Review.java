package domain;

import java.io.Serial;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "reviews")
@NoArgsConstructor
@AllArgsConstructor
public class Review implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private int score;
	private String beschrijving;

	@JsonIgnore
	@ManyToOne
	private Festival festival;

	@JsonIgnore
	@ManyToOne
	private Gebruiker gebruiker;

	public Review(int score, String beschrijving, Festival festival, Gebruiker gebruiker) {
		this.score = score;
		this.beschrijving = beschrijving;
		this.festival = festival;
		this.gebruiker = gebruiker;
	}
}
