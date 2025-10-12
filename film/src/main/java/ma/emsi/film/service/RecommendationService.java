package ma.emsi.film.service;

import ma.emsi.film.domain.entity.Recommendation;


public interface RecommendationService {
    Recommendation createRecommendation(Recommendation recommendation);
    Recommendation getRecommendationByUser(Long userId);
    Recommendation updateRecommendation(Recommendation recommendation);
    void deleteRecommendation(Long id);
}
