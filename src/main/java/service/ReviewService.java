package service;

import java.util.List;

import domain.Review;

public interface ReviewService {

	List<Review> findByFestivalIdSorted(Long id);

	double berekenGemiddeldeScore(Long id);

	void save(Review review);

}
