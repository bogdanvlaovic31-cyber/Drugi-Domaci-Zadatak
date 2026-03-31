package Resources;

import Entitys.Student;
import Services.StudentServices;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/Student")
public class StudentResources {

    @Inject
    private StudentServices studentServices;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Path("/AddStudent")

    public Response addStudent(Student student) {

        Student createdStudent = studentServices.createStudent(student);

        return Response.ok("Student has been created").build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/")
    public Response GetAllStudents() {

        List<Student> students = studentServices.findAllStudents();
        return Response.ok(students).build();
    }


    @GET
    @Path("/index/{indexNumber}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getStudentByIndex(@PathParam("indexNumber") String indexNumber) {
        Student student = studentServices.findStudentByIndexNumber(indexNumber);
        return Response.ok(student).build();
    }

    @GET
    @Path("/passports/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getStudentByPassport(@PathParam("id") Long id) {
        Student student = studentServices.findStudentByPassportId(id);

        if (student == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(student).build();
    }
}



