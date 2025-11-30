package lab10.lab10.mapper;

import lab10.lab10.dto.CountryDto;
import lab10.lab10.models.Country;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
class CountryMapperTest {

    @Autowired
    private CountryMapper countryMapper;

    @Test
    void convertEntityToDtoTest() {
        Country country = new Country();
        country.setId(1L);
        country.setName("United States");
        country.setCode("US");

        CountryDto countryDto = countryMapper.toDto(country);

        Assertions.assertNotNull(countryDto);

        Assertions.assertNotNull(countryDto.getId());
        Assertions.assertNotNull(countryDto.getName());
        Assertions.assertNotNull(countryDto.getCode());

        Assertions.assertEquals(country.getId(), countryDto.getId());
        Assertions.assertEquals(country.getName(), countryDto.getName());
        Assertions.assertEquals(country.getCode(), countryDto.getCode());
    }

    @Test
    void convertDtoToEntityTest() {
        CountryDto countryDto = CountryDto.builder()
                .id(1L)
                .name("Germany")
                .code("DE")
                .build();

        Country country = countryMapper.toEntity(countryDto);

        Assertions.assertNotNull(country);

        Assertions.assertNotNull(country.getId());
        Assertions.assertNotNull(country.getName());
        Assertions.assertNotNull(country.getCode());

        Assertions.assertEquals(countryDto.getId(), country.getId());
        Assertions.assertEquals(countryDto.getName(), country.getName());
        Assertions.assertEquals(countryDto.getCode(), country.getCode());
    }

    @Test
    void convertEntityListToDtoListTest() {
        List<Country> countries = new ArrayList<>();

        Country country1 = new Country();
        country1.setId(1L);
        country1.setName("United States");
        country1.setCode("US");
        countries.add(country1);

        Country country2 = new Country();
        country2.setId(2L);
        country2.setName("Germany");
        country2.setCode("DE");
        countries.add(country2);

        Country country3 = new Country();
        country3.setId(3L);
        country3.setName("Japan");
        country3.setCode("JP");
        countries.add(country3);

        List<CountryDto> countryDtos = countryMapper.toDtoList(countries);

        Assertions.assertNotNull(countryDtos);

        Assertions.assertEquals(countries.size(), countryDtos.size());

        for (int i = 0; i < countries.size(); i++) {
            Country country = countries.get(i);
            CountryDto countryDto = countryDtos.get(i);

            Assertions.assertNotNull(countryDto);
            Assertions.assertEquals(country.getId(), countryDto.getId());
            Assertions.assertEquals(country.getName(), countryDto.getName());
            Assertions.assertEquals(country.getCode(), countryDto.getCode());
        }
    }

    @Test
    void convertDtoListToEntityListTest() {
        List<CountryDto> countryDtos = new ArrayList<>();

        countryDtos.add(CountryDto.builder()
                .id(1L)
                .name("United States")
                .code("US")
                .build());

        countryDtos.add(CountryDto.builder()
                .id(2L)
                .name("Germany")
                .code("DE")
                .build());

        countryDtos.add(CountryDto.builder()
                .id(3L)
                .name("Japan")
                .code("JP")
                .build());

        List<Country> countries = countryMapper.toEntityList(countryDtos);

        Assertions.assertNotNull(countries);

        Assertions.assertEquals(countryDtos.size(), countries.size());

        for (int i = 0; i < countryDtos.size(); i++) {
            CountryDto countryDto = countryDtos.get(i);
            Country country = countries.get(i);

            Assertions.assertNotNull(country);
            Assertions.assertEquals(countryDto.getId(), country.getId());
            Assertions.assertEquals(countryDto.getName(), country.getName());
            Assertions.assertEquals(countryDto.getCode(), country.getCode());
        }
    }
}
