package Entitys;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import net.bytebuddy.dynamic.loading.ClassReloadingStrategy;

import java.util.Objects;

@Entity
@NamedQuery(name = Student.GET_ALL_STUDENTS, query = "SELECT s FROM Student s LEFT JOIN FETCH s.passport LEFT JOIN FETCH s.index")
public class Student {

    public static final String GET_ALL_STUDENTS = "getAllStudents";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_seq")
    @SequenceGenerator(name = "student_seq" , sequenceName = "student_seq", allocationSize = 1)

    public Long id;
    public String name;
    public String lastName;

    public Student() {
    }
    public Student(Long id, String name, String lastName) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
    }

    @OneToOne(cascade = CascadeType.ALL,  fetch = FetchType.LAZY, orphanRemoval = true)
    @JoinColumn(name = "index_id" , unique = true)
    public Index index;


    public Index getIndex() {
        return index;
    }

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "passport_id", unique = true)
    public Passport passport;


    public void setIndex(Index index) {
        this.index = index;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id) && Objects.equals(name, student.name) && Objects.equals(lastName, student.lastName) && Objects.equals(index, student.index);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, lastName, index);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", index=" + index +
                '}';
}
}



