package Services;

import Entitys.Country;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import java.util.List;

@Dependent
public class CountryServices {

    @Inject
    private EntityManager em;

    @Transactional
    public Country createCountry(Country country) {

        return em.merge(country);
    }

    @Transactional
    public List<Country> getCountries() {
        List<Country> countries = em.createNamedQuery(Country.GET_ALL_COUNTRIES, Country.class).getResultList();

        return countries;
    }
}
