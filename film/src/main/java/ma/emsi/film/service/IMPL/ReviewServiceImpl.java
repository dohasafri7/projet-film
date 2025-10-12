package ma.emsi.film.service.IMPL;

import ma.emsi.film.domain.entity.Review;
import ma.emsi.film.repository.ReviewRepository;
import ma.emsi.film.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    @Autowired
    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    @Override
    public Review createReview(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    @Transactional(readOnly = true)
    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Avis non trouvé : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Review> getReviewsByMedia(Long mediaId) {
        return reviewRepository.findByMediaId(mediaId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Review> getReviewsByUser(Long userId) {
        return reviewRepository.findByUserId(userId);
    }

    @Override
    public Review updateReview(Review review) {
        Review existing = getReviewById(review.getId());
        existing.setRating(review.getRating());
        existing.setComment(review.getComment());
        return reviewRepository.save(existing);
    }

    @Override
    public void deleteReview(Long id) {
        if (!reviewRepository.existsById(id)) {
            throw new EntityNotFoundException("Avis non trouvé : " + id);
        }
        reviewRepository.deleteById(id);
    }
}