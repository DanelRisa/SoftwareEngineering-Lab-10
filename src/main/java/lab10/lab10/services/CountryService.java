package lab10.lab10.services;

import lab10.lab10.dto.CountryDto;

import java.util.List;

public interface CountryService {
    List<CountryDto> getAllCountries();
    CountryDto getCountryById(Long id);
    CountryDto createCountry(CountryDto countryDto);
    CountryDto updateCountry(Long id, CountryDto countryDto);
    boolean deleteCountry(Long id);
}