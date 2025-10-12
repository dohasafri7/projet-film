package ma.emsi.film.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "media")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Media {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false)
    private String type; // "Book" ou "Movie"
    
    @Column(nullable = false)
    private String genre;
    
    @Column(columnDefinition = "TEXT")
    private String description;

    public Media(String title, String type, String genre, String description, Long id) {
        this.title = title;
        this.type = type;
        this.genre = genre;
        this.description = description;
        this.id = id;
    }
}
