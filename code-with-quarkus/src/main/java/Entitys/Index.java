package Entitys;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@NamedQuery(name = Index.GET_STUDENT_BY_INDEX_NUMBER, query = "SELECT s FROM Student s LEFT JOIN FETCH s.index LEFT JOIN FETCH s.passport WHERE s.index.indexNumber = :indexNumber")
public class Index {

    public static final String GET_STUDENT_BY_INDEX_NUMBER = "Index.getStudentByIndexNumber";

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "index_seq")
    @SequenceGenerator(name = "index_seq", sequenceName = "index_seq", allocationSize = 1)

    @Column(unique = true)
    public Long id;
    public String indexNumber;

    @OneToOne(mappedBy = "index")
    @JsonIgnore
    public Student student;

    public Index() {}

    public void setId(Long id) {
        this.id = id;
    }
    public void setIndexNumber(String indexNumber) {
        this.indexNumber = indexNumber;
    }
    public void setStudent(Student student) {
        this.student = student;
    }
    public Long getId() {
        return id;
    }
    public String getIndexNumber() {
        return indexNumber;
    }
    public Student getStudent() {
        return student;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Index)) return false;
        Index index = (Index) o;
        return id != null && id.equals(index.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Index{" +
                "id=" + id +
                ", indexNumber='" + indexNumber + '\'' +
                '}';
    }
}
