package app;

import jakarta.persistence.*;

import java.util.List;

public class StudentDao implements GenericDao<Student, Long> {

    private final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("hillel-persistence-unit");

    @Override
    public void save(Student entity) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(entity);
        tx.commit();
        em.close();
    }

    @Override
    public Student findById(Long id) {
        EntityManager em = emf.createEntityManager();
        Student student = em.find(Student.class, id);
        em.close();
        return student;
    }

    @Override
    public Student findByEmail(String email) {
        EntityManager em = emf.createEntityManager();
        Student s = em.createQuery(
                        "SELECT s FROM Student s WHERE s.email = :email", Student.class)
                .setParameter("email", email)
                .getSingleResult();
        em.close();
        return s;
    }

    @Override
    public List<Student> findAll() {
        EntityManager em = emf.createEntityManager();
        List<Student> list = em.createQuery("FROM Student", Student.class).getResultList();
        em.close();
        return list;
    }

    @Override
    public Student update(Student entity) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Student merged = em.merge(entity);
        tx.commit();
        em.close();
        return merged;
    }

    @Override
    public boolean deleteById(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        Student student = em.find(Student.class, id);
        if (student == null) {
            em.close();
            return false;
        }
        em.remove(student);
        tx.commit();
        em.close();
        return true;
    }
}
