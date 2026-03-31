package Services;

import Entitys.Cities;
import Entitys.Country;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import java.util.List;

@Dependent
public class CityServices {

    @Inject
    private EntityManager em;

    //Kreiranje city i povezivanje sa Country
    @Transactional
    public Cities creeateCity(Cities city, Long countryId){
        Country country = em.find(Country.class,countryId);
        if(country==null){
            throw new IllegalArgumentException("Country Not Found");
        }
        city.setCountry(country);
        return em.merge(city);
    }

    // Dodavanje svih gradova
    @Transactional
    public List<Cities> getAllCities(){
        return em.createQuery("SELECT c FROM Cities c",Cities.class).getResultList();
    }

    //Dodavanje svih gradova za odredenu zemlju
    @Transactional
    public List<Cities> getCitiesByCountryId(Long countryId){
        return em.createNamedQuery(Cities.GET_CITIES_FOR_COUNTRY_ID, Cities.class).setParameter("id",countryId).getResultList();
    }
}
