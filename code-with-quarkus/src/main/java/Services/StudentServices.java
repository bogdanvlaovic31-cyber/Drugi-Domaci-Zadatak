package Services;

import Entitys.Index;
import Entitys.Passport;
import Entitys.Student;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import java.util.List;

@Dependent
public class StudentServices {


    @Inject
    private EntityManager em;

    @Transactional
    public Student createStudent(Student student) {
        return em.merge(student);
    }

    @Transactional
    public List<Student> findAllStudents() {
        List<Student> students = em.createNamedQuery(Student.GET_ALL_STUDENTS, Student.class).getResultList();

        return students;
    }

    @Transactional
    public Student findStudentByIndexNumber(String indexNumber) {
        return em.createNamedQuery(Index.GET_STUDENT_BY_INDEX_NUMBER, Student.class)
                .setParameter("indexNumber", indexNumber)
                .getSingleResult();
    }


    @Transactional
    public Student findStudentByPassportId(Long passportId) {
        return em.createQuery(
                        "SELECT s FROM Student s " +
                                "LEFT JOIN FETCH s.index " +
                                "LEFT JOIN FETCH s.passport p " +
                                "WHERE p.id = :passportId", Student.class)
                .setParameter("passportId", passportId)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }
}
