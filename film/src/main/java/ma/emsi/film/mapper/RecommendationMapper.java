package ma.emsi.film.mapper;

import ma.emsi.film.domain.dto.Recommendation.RecommendationReadDTO;
import ma.emsi.film.domain.entity.Recommendation;

import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RecommendationMapper {

    RecommendationReadDTO toReadDTO(Recommendation recommendation);
}