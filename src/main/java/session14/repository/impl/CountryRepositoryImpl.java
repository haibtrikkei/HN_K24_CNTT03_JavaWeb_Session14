package session14.repository.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import session14.model.entity.Country;
import session14.repository.CountryRepository;

import java.util.List;
@Repository
public class CountryRepositoryImpl implements CountryRepository {
    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Country> findAll() {
        Session session = sessionFactory.openSession();
        try{
            return session.createQuery("from Country ").list();
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            session.close();
        }
        return null;
    }

    @Override
    public List<Country> findOnlyCountries() {
        Session session = sessionFactory.openSession();
        try{
            return session.createNativeQuery("select * from countries",Country.class).list();
        } catch (Exception e) {
            e.printStackTrace();
        }finally {
            session.close();
        }
        return null;
    }
}
