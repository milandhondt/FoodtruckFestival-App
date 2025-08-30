package service;

import java.util.List;

import domain.Inschrijving;

public interface InschrijvingService {

	void save(Inschrijving inschrijving);

	void saveInschrijving(Long festivalId, Inschrijving inschrijving, Long userId);

	void checkTotaalAantalTickets(Long gebruikerId);

	List<Inschrijving> findByGebruikerId(Long gebruikerId);
}
