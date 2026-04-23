package session14.repository.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import session14.model.entity.City;
import session14.repository.CityRepository;
@Repository
public class CityRepositoryImpl implements CityRepository {
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public boolean insertCity(City city) {
        Session session = sessionFactory.openSession();
        try{
            session.beginTransaction();
            session.persist(city);
            session.getTransaction().commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            session.getTransaction().rollback();
        }finally {
            session.close();
        }
        return false;
    }
}
