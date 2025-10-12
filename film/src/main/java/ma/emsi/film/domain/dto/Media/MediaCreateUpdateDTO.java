package ma.emsi.film.domain.dto.Media;



import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

public class MediaCreateUpdateDTO implements Serializable {

    @NotBlank
    private String title;

    @NotBlank
    private String type;

    @NotBlank
    private String genre;

    private String description;

    // Getters / Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description;}
}
