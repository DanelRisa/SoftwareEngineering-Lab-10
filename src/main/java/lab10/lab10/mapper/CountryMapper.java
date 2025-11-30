package lab10.lab10.mapper;

import lab10.lab10.dto.CountryDto;
import lab10.lab10.models.Country;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    CountryDto toDto(Country country);
    Country toEntity(CountryDto countryDto);
    List<CountryDto> toDtoList(List<Country> countries);
    List<Country> toEntityList(List<CountryDto> countryDtos);
}