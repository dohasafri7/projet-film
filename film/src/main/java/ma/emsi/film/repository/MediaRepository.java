package ma.emsi.film.repository;

import ma.emsi.film.domain.entity.Media;
import ma.emsi.film.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface MediaRepository extends JpaRepository<Media, Long> {
    List<Media> findByType(String type);
    List<Media> findByGenreContainingIgnoreCase(String genre);
    List<Media> findByTitleContainingIgnoreCase(String title);


}