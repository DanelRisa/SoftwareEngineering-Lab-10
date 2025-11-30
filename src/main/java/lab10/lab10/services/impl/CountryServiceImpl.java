package lab10.lab10.services.impl;

import lab10.lab10.dto.CountryDto;
import lab10.lab10.mapper.CountryMapper;
import lab10.lab10.models.Country;
import lab10.lab10.repositories.CountryRepository;
import lab10.lab10.services.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    @Override
    public List<CountryDto> getAllCountries() {
        List<Country> countries = countryRepository.findAll();
        return countryMapper.toDtoList(countries);
    }

    @Override
    public CountryDto getCountryById(Long id) {
        Country country = countryRepository.findById(id).orElse(null);
        if (Objects.isNull(country)) {
            return null;
        }
        return countryMapper.toDto(country);
    }

    @Override
    public CountryDto createCountry(CountryDto countryDto) {
        Country country = countryMapper.toEntity(countryDto);
        Country savedCountry = countryRepository.save(country);
        return countryMapper.toDto(savedCountry);
    }

    @Override
    public CountryDto updateCountry(Long id, CountryDto countryDto) {
        Country existingCountry = countryRepository.findById(id).orElse(null);
        if (Objects.isNull(existingCountry)) {
            return null;
        }

        existingCountry.setName(countryDto.getName());
        existingCountry.setCode(countryDto.getCode());

        Country updatedCountry = countryRepository.save(existingCountry);
        return countryMapper.toDto(updatedCountry);
    }

    @Override
    public boolean deleteCountry(Long id) {
        if (!countryRepository.existsById(id)) {
            return false;
        }
        countryRepository.deleteById(id);
        return true;
    }
}
