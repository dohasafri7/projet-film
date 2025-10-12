package ma.emsi.film.mapper;

import ma.emsi.film.domain.dto.Media.MediaCreateUpdateDTO;
import ma.emsi.film.domain.dto.Media.MediaReadDTO;
import ma.emsi.film.domain.entity.Media;

import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MediaMapper {

    @Mapping(target = "id", ignore = true)
    Media toEntity(MediaCreateUpdateDTO dto);

    MediaReadDTO toReadDTO(Media media);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Media partialUpdate(MediaCreateUpdateDTO dto, @MappingTarget Media media);
}