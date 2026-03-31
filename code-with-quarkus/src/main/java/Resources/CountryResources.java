package Resources;

import Entitys.Country;
import Services.CountryServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/Country")
public class CountryResources {

    @Inject
    private CountryServices countryServices;


    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/addCountry")

     public Response addCountry(Country country) {

        Country created = countryServices.createCountry(country);

        return Response.ok(created).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/")
    public Response getAllCountries() {

        List<Country> countrys = countryServices.getCountries();

        return Response.ok(countrys).build();
    }


}


