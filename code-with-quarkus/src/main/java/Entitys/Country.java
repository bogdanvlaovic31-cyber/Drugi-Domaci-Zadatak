package Entitys;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@NamedQuery(name = Country.GET_ALL_COUNTRIES, query = "select c from Country c left join fetch c.cities")
@NamedQuery(name = Country.GET_ALL_COUNTRIES_BY_NAME, query = "select c from Country c where c.name = :nameC")
public class Country {

    public static final String GET_ALL_COUNTRIES = "Country.getAllCountries";
    public static final String GET_ALL_COUNTRIES_BY_NAME = "Country.getAllCountriesByName";


    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "country_seq")
    @SequenceGenerator(name = "country_seq", sequenceName = "country_seq", allocationSize = 1)

    public Long id;
    public String name;

    public Country(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    @OneToMany(
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @JoinColumn(name = "country_id")
    private List<Cities> cities =   new ArrayList<>();


    public Country() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Cities> getCities() {
        return cities;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {this.name = name;}

    public void setCities(List<Cities> cities) {
        this.cities = cities;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Country country = (Country) o;
        return Objects.equals(id, country.id) && Objects.equals(name, country.name) && Objects.equals(cities, country.cities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, cities);
    }

    @Override
    public String toString() {
        return "Country{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", cities=" + cities +
                '}';
    }
}
