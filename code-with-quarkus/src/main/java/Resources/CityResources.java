package Resources;

import Entitys.Cities;
import Services.CityServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/City")
public class CityResources {

    @Inject
    private CityServices cityServices;

    //Dodavanje grada (sa countryId)
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/addCity/{countryId}")
    public Response addCity(Cities city, @PathParam("countryId") long countryId) {
        try {
            Cities created = cityServices.creeateCity(city, countryId);
            return Response.ok(created).build();
        }catch(IllegalArgumentException e){
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    //Dodavanje Svih gradova
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/")
    public Response getAllCities() {
        List<Cities> cities = cityServices.getAllCities();
        return Response.ok(cities).build();
    }

    //Vracanje gradova po ID-u zemlje
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/getCitiesByCountry/{CountryId}")
    public Response getCitiesByCountry(@PathParam("CountryId") long CountryId) {
        List<Cities> cities = cityServices.getCitiesByCountryId(CountryId);
        return Response.ok(cities).build();
    }
}
