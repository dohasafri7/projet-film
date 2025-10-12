package ma.emsi.film.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "recommendations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recommendation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Long userId;
    
    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinTable(
        name = "recommendation_media",
        joinColumns = @JoinColumn(name = "recommendation_id"),
        inverseJoinColumns = @JoinColumn(name = "media_id")
    )
    private List<Media> recommendedMedia;

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setRecommendedMedia(List<Media> recommendedMedia) {
        this.recommendedMedia = recommendedMedia;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public List<Media> getRecommendedMedia() {
        return recommendedMedia;
    }

    public Recommendation(List<Media> recommendedMedia, Long id, Long userId) {
        this.recommendedMedia = recommendedMedia;
        this.id = id;
        this.userId = userId;
    }
}
