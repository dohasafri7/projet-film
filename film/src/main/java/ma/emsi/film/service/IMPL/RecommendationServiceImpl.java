package ma.emsi.film.service.IMPL;



import jakarta.persistence.EntityNotFoundException;
import ma.emsi.film.domain.entity.Recommendation;
import ma.emsi.film.repository.RecommendationRepository;
import ma.emsi.film.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RecommendationServiceImpl implements RecommendationService {

    private final RecommendationRepository recommendationRepository;

    @Autowired
    public RecommendationServiceImpl(RecommendationRepository recommendationRepository) {
        this.recommendationRepository = recommendationRepository;
    }

    @Override
    public Recommendation createRecommendation(Recommendation recommendation) {
        return recommendationRepository.save(recommendation);
    }

    @Override
    @Transactional(readOnly = true)
    public Recommendation getRecommendationByUser(Long userId) {
        return recommendationRepository.findByUserId(userId)
                .orElseThrow(() -> new EntityNotFoundException("Aucune recommandation trouvée pour l’utilisateur : " + userId));
    }

    @Override
    public Recommendation updateRecommendation(Recommendation recommendation) {
        Recommendation existing = recommendationRepository.findById(recommendation.getId())
                .orElseThrow(() -> new EntityNotFoundException("Recommandation non trouvée : " + recommendation.getId()));
        existing.setRecommendedMedia(recommendation.getRecommendedMedia());
        return recommendationRepository.save(existing);
    }

    @Override
    public void deleteRecommendation(Long id) {
        if (!recommendationRepository.existsById(id)) {
            throw new EntityNotFoundException("Recommandation non trouvée : " + id);
        }
        recommendationRepository.deleteById(id);
}
}
