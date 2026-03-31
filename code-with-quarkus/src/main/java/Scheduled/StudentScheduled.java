package Scheduled;

import Entitys.Student;
import Services.StudentServices;
import io.quarkus.scheduler.Scheduled;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


import java.util.List;

@ApplicationScoped
public class StudentScheduled {

    @Inject
    StudentServices studentServices;

    @Scheduled(cron = "0 * * * * ?")
    void countStudents() {
        List<Student> students = studentServices.findAllStudents();

        System.out.println("Number of students: " + students.size());
    }


}
