package Entitys;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Objects;




@Entity
@NamedQuery(name = Cities.GET_CITIES_FOR_COUNTRY_ID, query = "select c from Cities c where c.country.id = :id")
public class Cities {

    public static final String GET_CITIES_FOR_COUNTRY_ID = "Cities.getCitiesForCountry";
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "cities_seq")
    @SequenceGenerator(name = "cities_seq", sequenceName = "cities_seq",allocationSize = 1)

    private Long id;

    private String name;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "country_id")
    private Country country;

    public Country getCountry() {
        return country;
    }

    public void setCountry(Country country) {
        this.country = country;
    }

    public Long getId(){
        return id;
    }

   public void setId(Long id){
        this.id = id;
   }

   public String getName() {
        return name;
   }

   public void setName(String name) {
        this.name = name;
   }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cities cities = (Cities) o;
        return Objects.equals(id, cities.id) && Objects.equals(name, cities.name) && Objects.equals(country, cities.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, country);
    }

    @Override
    public String toString() {
        return "Cities{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", country=" + country +
                '}';
    }
}
