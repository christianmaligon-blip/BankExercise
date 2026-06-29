package com.spring.hibernate_demo.dao;

import org.springframework.stereotype.Repository;
import com.spring.hibernate_demo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import java.util.List;

@Repository
public class StudentDaoImplement implements StudentDao {
  
  //define the field for entity manager
  private EntityManager em;
  
  //inject entity manager using constructor injection
  public StudentDaoImplement(EntityManager em) {
    this.em = em;
  }
  
  //implement save method
  @Override
  @Transactional
  public void save(Student theStudent) {
    em.persist(theStudent);
  }
  
  @Override
  public Student findById(int id) {
    return em.find(Student.class, id);
  }
  
  @Override
  public List<Student> findAll() {
    //create query
    TypedQuery<Student> query = em.createQuery("FROM Student order by lastname", Student.class);
    
    //return query results
    return query.getResultList();
  }
  
  @Override
  public List<Student> findByLastName(String lastname) {
    //create a query
    TypedQuery<Student> query = em.createQuery("FROM Student WHERE lastname=:data", Student.class);
    
    //set query parameter
    query.setParameter("data", lastname);
    
    //return query results
    return query.getResultList();
  }
  
  @Override
  @Transactional
  public void update(Student theStudent) {
    em.merge(theStudent);
  }
  
  @Override
  @Transactional
  public void delete(int id) {
    //retrieve the student
    Student student = em.find(Student.class, id);
    
    //delete student
    em.remove(student);
  }
  
  @Override
  @Transactional
  public int deleteAll() {
    int numRows = em.createQuery("Delete from Student").executeUpdate();
    
    return numRows;
  }
}
