package ma.emsi.film.controller;

import ma.emsi.film.domain.entity.Recommendation;
import ma.emsi.film.service.RecommendationService;
import ma.emsi.film.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recommendations")
@CrossOrigin(origins = "*")
public class RecommendationController {

    private final RecommendationService recommendationService;

    @Autowired
    public RecommendationController(RecommendationService recommendationService) {
        this.recommendationService = recommendationService;
    }

    @PostMapping
    public ResponseEntity<Recommendation> createRecommendation(@RequestBody Recommendation recommendation) {
        return ResponseEntity.ok(recommendationService.createRecommendation(recommendation));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Recommendation> getRecommendationByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(recommendationService.getRecommendationByUser(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recommendation> updateRecommendation(@PathVariable Long id, @RequestBody Recommendation recommendation) {
        recommendation.setId(id);
        return ResponseEntity.ok(recommendationService.updateRecommendation(recommendation));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecommendation(@PathVariable Long id) {
        recommendationService.deleteRecommendation(id);
        return ResponseEntity.noContent().build();
}
}
