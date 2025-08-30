package repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import domain.Inschrijving;

public interface InschrijvingRepository extends JpaRepository<Inschrijving, Long> {

	List<Inschrijving> findByGebruikerId(Long userId);

}
