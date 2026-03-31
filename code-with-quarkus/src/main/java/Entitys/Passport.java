package Entitys;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@NamedQuery(
        name = Passport.GET_STUDENT_BY_PASSPORT_ID,
        query = "SELECT p.student FROM Passport p WHERE p.id = :id"
)
public class Passport {

    public static final String GET_STUDENT_BY_PASSPORT_ID = "GetStudentByPassportId";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "passport_seq")
    @SequenceGenerator(name = "passport_seq", sequenceName = "passport_seq", allocationSize = 1)


    public Long id;

    public String passportCode;

    @OneToOne(mappedBy = "passport")
    @JsonIgnore
    private Student student;

    public Passport() {}

    public void SetPassportCode(String passportCode) {
        this.passportCode = passportCode;
    }
    public String getPassportCode() {
        return passportCode;
    }
    public Student getStudent() {
        return student;
    }
    public void setStudent(Student student) {
        this.student = student;
    }



    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Passport passport = (Passport) o;
        return Objects.equals(id, passport.id) && Objects.equals(passportCode, passport.passportCode) && Objects.equals(student, passport.student);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, passportCode, student);
    }

    @Override
    public String toString() {
        return "Passport{" +
                "id=" + id +
                ", passportCode='" + passportCode + '\'' +
                '}';
    }
}
