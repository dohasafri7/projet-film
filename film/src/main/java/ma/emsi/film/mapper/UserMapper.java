package ma.emsi.film.mapper;

import ma.emsi.film.domain.dto.User.UserCreateUpdateDto;
import ma.emsi.film.domain.dto.User.UserReadDTO;
import ma.emsi.film.domain.entity.User;

import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    User toEntity(UserCreateUpdateDto dto);

    UserReadDTO toReadDTO(User user);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    User partialUpdate(UserCreateUpdateDto dto, @MappingTarget User user);
}