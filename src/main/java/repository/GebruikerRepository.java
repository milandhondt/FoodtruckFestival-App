package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import domain.Gebruiker;

public interface GebruikerRepository extends JpaRepository<Gebruiker, Long> {
	Gebruiker findByUsername(String username);
}
