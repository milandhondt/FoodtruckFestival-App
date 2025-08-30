package service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import domain.Review;
import repository.ReviewRepository;

public class ReviewServiceImpl implements ReviewService {

	@Autowired
	private ReviewRepository reviewRepository;

	@Override
	public List<Review> findByFestivalIdSorted(Long festivalId) {
		return reviewRepository.findByFestivalIdOrderByScoreDesc(festivalId);
	}

	@Override
	public double berekenGemiddeldeScore(Long festivalId) {
		List<Review> reviews = reviewRepository.findByFestivalId(festivalId);
		return reviews.stream().mapToInt(Review::getScore).average().orElse(0.0);
	}

	@Override
	public void save(Review review) {
		reviewRepository.save(review);
	}

}
