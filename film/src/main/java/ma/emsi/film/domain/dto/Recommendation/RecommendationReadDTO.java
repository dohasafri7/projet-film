package ma.emsi.film.domain.dto.Recommendation;



import java.io.Serializable;
import java.util.List;

public class RecommendationReadDTO implements Serializable {
    private Long id;
    private Long userId;
    private List<Long> recommendedMediaIds;

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public List<Long> getRecommendedMediaIds() { return recommendedMediaIds; }
    public void setRecommendedMediaIds(List<Long> recommendedMediaIds) { this.recommendedMediaIds = recommendedMediaIds;}
}