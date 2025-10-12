package ma.emsi.film.domain.dto.Review;



import java.io.Serializable;

public class ReviewReadDTO implements Serializable {
    private Long id;
    private Double rating;
    private String comment;
    private Long userId;
    private Long mediaId;

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getMediaId() { return mediaId; }
    public void setMediaId(Long mediaId) { this.mediaId=mediaId;}
}
