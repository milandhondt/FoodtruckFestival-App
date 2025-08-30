package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import domain.Festival;
import domain.Inschrijving;
import exceptions.TicketLimietBereiktException;
import repository.InschrijvingRepository;

public class InschrijvingServiceImpl implements InschrijvingService {

	@Autowired
	private InschrijvingRepository inschrijvingRepository;

	@Autowired
	private FestivalService festivalService;

	@Override
	public void save(Inschrijving inschrijving) {
		inschrijvingRepository.save(inschrijving);
	}

	@Override
	public void saveInschrijving(Long festivalId, Inschrijving inschrijving, Long userId) {
		Festival festival = festivalService.findById(festivalId);
		inschrijving.setFestival(festival);
		inschrijving.setId(null);
		checkTotaalAantalTickets(userId);

		save(inschrijving);
		festivalService.verminderTickets(festival, inschrijving.getAantalTickets());
	}

	@Override
	public void checkTotaalAantalTickets(Long gebruikerId) {
		List<Inschrijving> ticketsVoorUser = findByGebruikerId(gebruikerId);

		int totaalTickets = ticketsVoorUser.stream().mapToInt(Inschrijving::getAantalTickets).sum();

		if (totaalTickets > Inschrijving.MAX_TICKETS_PER_USER) {
			throw new TicketLimietBereiktException();
		}
	}

	@Override
	public List<Inschrijving> findByGebruikerId(Long gebruikerId) {
		return inschrijvingRepository.findByGebruikerId(gebruikerId);
	}

}
