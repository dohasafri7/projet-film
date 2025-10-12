package ma.emsi.film.repository;

import ma.emsi.film.domain.entity.Recommendation;
import ma.emsi.film.domain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
  Optional<Recommendation> findByUserId(Long userId);
  }