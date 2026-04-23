package session14.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import session14.model.entity.Country;
import session14.repository.CountryRepository;
import session14.service.CountryService;

import java.util.List;
@Service
public class CountryServiceImpl implements CountryService {
    @Autowired
    private CountryRepository countryRepository;

    @Override
    public List<Country> getCountries() {
        return countryRepository.findAll();
    }

    @Override
    public List<Country> getOnlyCountries() {
        return countryRepository.findOnlyCountries();
    }
}
