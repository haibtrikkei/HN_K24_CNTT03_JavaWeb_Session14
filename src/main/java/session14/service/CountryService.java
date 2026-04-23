package session14.service;

import session14.model.entity.Country;

import java.util.List;

public interface CountryService {
    List<Country> getCountries();
    List<Country> getOnlyCountries();
}
