package perform;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import domain.Festival;
import jakarta.annotation.PostConstruct;
import util.Categorie;

@Component
public class PerformRest {
	private final String SERVER_URI = "http://localhost:8080/api";
	private final WebClient webClient = WebClient.create(SERVER_URI);

	public PerformRest() {
		System.out.println("Start van Rest WebClient!");
	}

	@PostConstruct
	public void init() {

		List<Categorie> categorieën = Arrays.stream(Categorie.values()).collect(Collectors.toList());

		for (Categorie categorie : categorieën) {
			System.out.printf("""
					=======================================
					===== Festivals voor categorie %s =====
					=======================================
					""", categorie.toString());
			getFestivalsByCategorie(categorie);
		}

		System.out.println("""
					=======================================
					====== Tickets voor festivalId 1 ======
					=======================================
				""");
		getAantalTickets(1L);

	}

	public void getAantalTickets(Long festivalId) {
		webClient.get().uri("/festivals/{id}/tickets", festivalId).retrieve().bodyToMono(Integer.class)
				.doOnSuccess(a -> System.out.printf("Aantal tickets: %d", a)).doOnError(Throwable::printStackTrace)
				.block();
	}

	public void getFestivalsByCategorie(Categorie categorie) {
		Objects.requireNonNull(webClient.get().uri("/festivals/{categorie}", categorie).retrieve()
				.bodyToMono(Festival[].class).doOnSuccess(festivals -> {
					if (festivals != null) {
						for (Festival festival : festivals) {
							printFestival(festival);
						}
					}
				}).doOnError(Throwable::printStackTrace).block());
	}

	private void printFestival(Festival festival) {
		StringBuilder sb = new StringBuilder();
		sb.append("Festival ID: ").append(festival.getId()).append("\n");
		sb.append("Naam: ").append(festival.getNaam()).append("\n");
		sb.append("Datum: ").append(festival.getDatum()).append("\n");
		sb.append("Tijd: ").append(festival.getTijd()).append("\n");
		sb.append("Festivalcode 1: ").append(festival.getFestivalCode1()).append("\n");
		sb.append("Festivalcode 2: ").append(festival.getFestivalCode2()).append("\n");
		sb.append("Beschikbare tickets: ").append(festival.getBeschikbareTickets()).append("\n");
		sb.append("Prijs: ").append(String.format("€%.2f", festival.getPrijs())).append("\n");
		sb.append("Locatie: ").append(festival.getLocatie()).append("\n");
		sb.append("Categorie: ").append(festival.getCategorie()).append("\n");

		sb.append("Standhouders: ").append("\n");
		if (festival.getStandhouders() != null && !festival.getStandhouders().isEmpty()) {
			for (int i = 0; i < festival.getStandhouders().size(); i++) {
				sb.append("  - ").append(festival.getStandhouders().get(i).getNaam()).append("\n");
			}
		} else {
			sb.append("  Geen standhouders\n");
		}

		sb.append("Aantal inschrijvingen: ")
				.append(festival.getInschrijvingen() != null ? festival.getInschrijvingen().size() : 0).append("\n");

		sb.append("Aantal reviews: ").append(festival.getReviews() != null ? festival.getReviews().size() : 0)
				.append("\n");

		System.out.println(sb.toString());
	}

}
