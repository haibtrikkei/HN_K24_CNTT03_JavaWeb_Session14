package session14.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import session14.model.entity.City;
import session14.repository.CityRepository;
import session14.service.CityService;
@Service
public class CityServiceImpl implements CityService {
    @Autowired
    private CityRepository cityRepository;

    @Override
    public boolean insertCity(City city) {
        return cityRepository.insertCity(city);
    }
}
