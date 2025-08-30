package service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import domain.Festival;
import domain.Gebruiker;
import exceptions.CategorieOngeldigException;
import exceptions.FestivalNotFoundException;
import repository.FestivalRepository;
import util.Categorie;

public class FestivalServiceImpl implements FestivalService {

	@Autowired
	private FestivalRepository festivalRepository;

	@Override
	public Festival findById(Long id) {
		return festivalRepository.findById(id).orElseThrow(FestivalNotFoundException::new);
	}

	@Override
	public List<Festival> getAllSortedByDateAndTime() {
		return festivalRepository.findAllByOrderByDatumAscTijdAsc();
	}

	@Override
	public boolean isIngeschreven(Gebruiker gebruiker, Long id) {
		Festival festival = findById(id);
		return festival.getInschrijvingen().stream().anyMatch(i -> i.getGebruiker().getId().equals(gebruiker.getId()));
	}

	@Override
	public boolean heeftReviewGeschreven(Gebruiker gebruiker, Long id) {
		Festival festival = findById(id);
		return festival.getReviews().stream().anyMatch(r -> r.getGebruiker().getId().equals(gebruiker.getId()));
	}

	@Override
	public void save(Festival festival) {
		festivalRepository.save(festival);
	}

	@Override
	public List<Festival> getFestivalsByCategorie(String categorieStr) {
		try {
			Categorie categorie = Arrays.stream(Categorie.values()).filter(c -> c.name().equalsIgnoreCase(categorieStr))
					.findFirst().orElseThrow(CategorieOngeldigException::new);

			return festivalRepository.findByCategorie(categorie);
		} catch (IllegalArgumentException e) {
			throw new CategorieOngeldigException();
		}
	}

	@Override
	public Integer getAantalTickets(Long id) {
		return findById(id).getBeschikbareTickets();
	}

	@Override
	public void verminderTickets(Festival festival, int aantal) {
		int nieuwAantal = festival.getBeschikbareTickets() - aantal;
		festival.setBeschikbareTickets(nieuwAantal);
		save(festival);

	}

}