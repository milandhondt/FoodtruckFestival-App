package domain;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.NumberFormat;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import util.Categorie;
import util.DateDeserializer;
import util.DateSerializer;
import util.Locatie;
import util.TimeDeserializer;
import util.TimeSerializer;
import validator.DatumConstraint;
import validator.FestivalCodeConstraint;
import validator.StandhouderConstraint;

@Table(name = "festivals", uniqueConstraints = {
		@UniqueConstraint(name = "unique_festival_date_time", columnNames = { "date", "time" }),
		@UniqueConstraint(name = "unique_festival_categorie_date", columnNames = { "categorie", "date" }), })
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@FestivalCodeConstraint
@StandhouderConstraint(message = "{festival.standhouders.uniek}")
public class Festival implements Serializable {

	public static final String STARTDATUM = "2025-07-01";
	public static final String EINDDATUM = "2025-09-30";

	@Serial
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column
	@Pattern(regexp = "^[a-zA-Z]{3}.*", message = "{festival.naam.ongeldig.formaat}")
	@NotBlank(message = "{festival.naam.leeg}")
	private String naam;

	@Column
	@NotNull(message = "{festival.datum.leeg}")
	@DatumConstraint(startDate = STARTDATUM, endDate = EINDDATUM)
	@JsonSerialize(using = DateSerializer.class)
	@JsonDeserialize(using = DateDeserializer.class)
	private LocalDate datum;

	@Column
	@NotNull(message = "{festival.tijd.leeg}")
	@JsonSerialize(using = TimeSerializer.class)
	@JsonDeserialize(using = TimeDeserializer.class)
	private LocalTime tijd;

	@Column
	@NotBlank(message = "{festival.code1.leeg}")
	private String festivalCode1;

	@Column
	@NotBlank(message = "{festival.code2.leeg}")
	private String festivalCode2;

	@Max(value = 250, message = "{festival.beschikbareTickets.max}")
	private int beschikbareTickets;

	@Column(precision = 10)
	@DecimalMin(value = "10.50", inclusive = true, message = "{festival.prijs.min}")
	@DecimalMax(value = "40.00", inclusive = false, message = "{festival.prijs.max}")
	@NotNull(message = "{festival.prijs.leeg}")
	@NumberFormat(pattern = "0.00")
	private double prijs;

	@Enumerated(EnumType.STRING)
	private Locatie locatie;

	@Enumerated(EnumType.STRING)
	private Categorie categorie;

	@ManyToMany
	@JoinTable(name = "festival_standhouders", joinColumns = @JoinColumn(name = "festival_id"), inverseJoinColumns = @JoinColumn(name = "standhouder_id"))
	private List<Standhouder> standhouders = new ArrayList<>();

	@OneToMany(mappedBy = "festival")
	private List<Inschrijving> inschrijvingen = new ArrayList<>();

	@OneToMany(mappedBy = "festival")
	private List<Review> reviews = new ArrayList<>();

	public Festival(String naam, LocalDate datum, LocalTime tijd, String festivalCode1, String festivalCode2,
			int beschikbareTickets, double prijs, Locatie locatie, Categorie categorie,
			List<Standhouder> standhouders) {
		this.naam = naam;
		this.datum = datum;
		this.tijd = tijd;
		this.festivalCode1 = festivalCode1;
		this.festivalCode2 = festivalCode2;
		this.beschikbareTickets = beschikbareTickets;
		this.prijs = prijs;
		this.locatie = locatie;
		this.categorie = categorie;
		this.standhouders = standhouders;
	}

	public boolean heeftPlaatsGevonden() {
		return this.getDatum().atTime(this.getTijd()).isBefore(LocalDateTime.now());
	}

	public boolean heeftBeschikbareTickets() {
		return beschikbareTickets > 0;
	}

	public boolean ligtBinnenPeriode() {
		LocalDate start = LocalDate.parse(STARTDATUM);
		LocalDate eind = LocalDate.parse(EINDDATUM);
		return datum != null && !datum.isBefore(start) && !datum.isAfter(eind);
	}

}
