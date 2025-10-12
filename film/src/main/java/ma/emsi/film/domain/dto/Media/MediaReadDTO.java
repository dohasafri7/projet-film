package ma.emsi.film.domain.dto.Media;



import java.io.Serializable;

public class MediaReadDTO implements Serializable {
    private Long id;
    private String title;
    private String type;
    private String genre;
    private String description;

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description;}
}
