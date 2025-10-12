package ma.emsi.film.mapper;

import ma.emsi.film.domain.dto.Review.ReviewCreateUpdateDTO;
import ma.emsi.film.domain.dto.Review.ReviewReadDTO;
import ma.emsi.film.domain.entity.Review;

import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ReviewMapper {

    @Mapping(target = "id", ignore = true)
    Review toEntity(ReviewCreateUpdateDTO dto);

    ReviewReadDTO toReadDTO(Review review);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Review partialUpdate(ReviewCreateUpdateDTO dto, @MappingTarget Review review);
}