package ma.emsi.film.service;

import ma.emsi.film.domain.entity.Review;
import java.util.List;
public interface ReviewService {

    Review createReview(Review review);
    Review getReviewById(Long id);
    List<Review> getReviewsByMedia(Long mediaId);
    List<Review> getReviewsByUser(Long userId);
    Review updateReview(Review review);
    void deleteReview(Long id);
}
