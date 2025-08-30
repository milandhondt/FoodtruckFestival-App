package domain;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import util.Role;

@Entity
@Getter
@Setter
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
public class Gebruiker implements Serializable {

	@Serial
	private static final long serialVersionUID = 1L;

	public Gebruiker(Role role, String username, String password) {
		this.role = role;
		this.username = username;
		this.password = password;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String username;
	private String password;
	private Role role;

	@OneToMany(mappedBy = "gebruiker")
	private List<Inschrijving> inschrijvingen = new ArrayList<>();

	@OneToMany(mappedBy = "gebruiker")
	private List<Review> reviews = new ArrayList<>();
}
