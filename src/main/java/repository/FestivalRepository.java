package repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import domain.Festival;
import util.Categorie;

public interface FestivalRepository extends JpaRepository<Festival, Long> {

	List<Festival> findAllByOrderByDatumAscTijdAsc();

	List<Festival> findByCategorie(Categorie categorie);

}
