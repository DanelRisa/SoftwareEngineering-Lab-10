package lab10.lab10.services;

import lab10.lab10.dto.CountryDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import java.util.Random;

@SpringBootTest
class CountryServiceTest {

    @Autowired
    private CountryService countryService;

    @Test
    void getAllCountriesTest() {
        List<CountryDto> countries = countryService.getAllCountries();

        Assertions.assertNotNull(countries);

        Assertions.assertNotEquals(0, countries.size());

        for (CountryDto country : countries) {
            Assertions.assertNotNull(country);
            Assertions.assertNotNull(country.getId());
            Assertions.assertNotNull(country.getName());
            Assertions.assertNotNull(country.getCode());
        }
    }

    @Test
    void getCountryByIdTest() {
        List<CountryDto> countries = countryService.getAllCountries();
        Assertions.assertFalse(countries.isEmpty());

        Random random = new Random();
        int randomIndex = random.nextInt(countries.size());
        Long existingCountryId = countries.get(randomIndex).getId();

        CountryDto country = countryService.getCountryById(existingCountryId);

        Assertions.assertNotNull(country);
        Assertions.assertEquals(existingCountryId, country.getId());
        Assertions.assertNotNull(country.getName());
        Assertions.assertNotNull(country.getCode());

        CountryDto nonExistentCountry = countryService.getCountryById(-1L);
        Assertions.assertNull(nonExistentCountry);
    }

    @Test
    void createCountryTest() {
        CountryDto newCountry = CountryDto.builder()
                .name("France")
                .code("FR")
                .build();

        CountryDto createdCountry = countryService.createCountry(newCountry);

        Assertions.assertNotNull(createdCountry);
        Assertions.assertNotNull(createdCountry.getId());
        Assertions.assertEquals(newCountry.getName(), createdCountry.getName());
        Assertions.assertEquals(newCountry.getCode(), createdCountry.getCode());

        CountryDto retrievedCountry = countryService.getCountryById(createdCountry.getId());
        Assertions.assertNotNull(retrievedCountry);
        Assertions.assertEquals(createdCountry.getId(), retrievedCountry.getId());
        Assertions.assertEquals(createdCountry.getName(), retrievedCountry.getName());
        Assertions.assertEquals(createdCountry.getCode(), retrievedCountry.getCode());
    }

    @Test
    void updateCountryTest() {
        List<CountryDto> countries = countryService.getAllCountries();
        Assertions.assertFalse(countries.isEmpty());

        CountryDto existingCountry = countries.get(0);
        Long countryId = existingCountry.getId();

        CountryDto updatedData = CountryDto.builder()
                .name("Updated Country Name")
                .code("UC")
                .build();

        CountryDto updatedCountry = countryService.updateCountry(countryId, updatedData);

        Assertions.assertNotNull(updatedCountry);
        Assertions.assertEquals(countryId, updatedCountry.getId());
        Assertions.assertEquals(updatedData.getName(), updatedCountry.getName());
        Assertions.assertEquals(updatedData.getCode(), updatedCountry.getCode());

        CountryDto retrievedCountry = countryService.getCountryById(countryId);
        Assertions.assertNotNull(retrievedCountry);
        Assertions.assertEquals(updatedData.getName(), retrievedCountry.getName());
        Assertions.assertEquals(updatedData.getCode(), retrievedCountry.getCode());

        CountryDto nonExistentUpdate = countryService.updateCountry(-1L, updatedData);
        Assertions.assertNull(nonExistentUpdate);
    }

    @Test
    void deleteCountryTest() {
        CountryDto newCountry = CountryDto.builder()
                .name("Test Country for Delete")
                .code("TD")
                .build();

        CountryDto createdCountry = countryService.createCountry(newCountry);
        Long countryId = createdCountry.getId();

        Assertions.assertNotNull(countryService.getCountryById(countryId));

        boolean deleteResult = countryService.deleteCountry(countryId);
        Assertions.assertTrue(deleteResult);

        CountryDto deletedCountry = countryService.getCountryById(countryId);
        Assertions.assertNull(deletedCountry);

        boolean nonExistentDelete = countryService.deleteCountry(-1L);
        Assertions.assertFalse(nonExistentDelete);
    }
}
