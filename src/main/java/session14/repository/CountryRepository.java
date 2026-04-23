package session14.repository;

import session14.model.entity.Country;

import java.util.List;

public interface CountryRepository {
    List<Country> findAll();
    List<Country> findOnlyCountries();
}
