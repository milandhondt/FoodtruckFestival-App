package service;

import java.util.List;

import domain.Festival;
import domain.Gebruiker;

public interface FestivalService {
	Festival findById(Long id);

	List<Festival> getAllSortedByDateAndTime();

	boolean isIngeschreven(Gebruiker gebruiker, Long id);

	boolean heeftReviewGeschreven(Gebruiker gebruiker, Long id);

	void save(Festival festival);

	List<Festival> getFestivalsByCategorie(String categorie);

	Integer getAantalTickets(Long id);

	void verminderTickets(Festival festival, int aantal);
}
