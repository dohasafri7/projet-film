package ma.emsi.film.domain.dto.Review;


import jakarta.validation.constraints.NotNull;
import java.io.Serializable;

public class ReviewCreateUpdateDTO implements Serializable {

    @NotNull
    private Double rating;

    private String comment;

    @NotNull
    private Long userId;

    @NotNull
    private Long mediaId;

    // Getters / Setters
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getMediaId() { return mediaId; }
    public void setMediaId(Long mediaId) { this.mediaId=mediaId;}
}
