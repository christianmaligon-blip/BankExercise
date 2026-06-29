package com.spring.hibernate_advanced_demo.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.spring.hibernate_advanced_demo.entity.Course;
import com.spring.hibernate_advanced_demo.entity.Instructor;
import com.spring.hibernate_advanced_demo.entity.InstructorDetail;
import com.spring.hibernate_advanced_demo.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class AppDaoImplement implements AppDao {
  private EntityManager em;
  
  public AppDaoImplement(EntityManager em) {
    this.em = em;
  }
  
  @Override
  @Transactional
  public void save(Instructor theInstructor) {
    em.persist(theInstructor);
  }
  
  @Override
  public Instructor findInstructorById(int id) {
    return em.find(Instructor.class, id);
  }
  
  @Override
  @Transactional
  public void deleteInstructorId(int id) {
    //fetch instructor details
    Instructor ins = em.find(Instructor.class, id);
    
    //delete instructor
    em.remove(ins);
  }
  
  @Override
  public InstructorDetail findInstructorDetailById(int id) {
    return em.find(InstructorDetail.class, id);
  }
  
  @Override
  @Transactional
  public void deleteInstructorDetail(int id) {
    //fetch instructor details
    InstructorDetail inDeets = em.find(InstructorDetail.class, id);
    
    //remove the associated object reference
    inDeets.getInstructor().setInstructorDeets(null);
    
    //delete instructor
    em.remove(inDeets);
  }
  
  @Override
  public List<Course> findCourseByInstructorId(int id) {
    //create query
    TypedQuery<Course> query = em.createQuery("FROM Course WHERE instructor.id=:data", Course.class);
    
    query.setParameter("data", id);
    
    List<Course> courses = query.getResultList();
    
    return courses;
  }
  
  @Override
  public Instructor findInstructorByIdJoinFetch(int id) {
    //create query
    TypedQuery<Instructor> query = em.createQuery("SELECT i from Instructor i "
                                                  + "JOIN FETCH i.courses " 
                                                  + "JOIN FETCH i.instructorDeets "
                                                  + "WHERE i.id=:data", Instructor.class);
    query.setParameter("data", id);
    
    Instructor ins = query.getSingleResult();
    
    return ins;
  }
  
  @Override
  @Transactional
  public void update(Instructor ins) {
    em.merge(ins);
  }
  
  @Override
  @Transactional
  public void deleteInstructorById(int id) {
    //fetch instructor
    Instructor ins = em.find(Instructor.class, id);
    
    //break the associations of courses for instructor
    List<Course> courses = ins.getCourse();
    for(Course c:courses) {
      //remove instructor from courses
      c.setInstructor(null);
    }
    
    //delete only the instructor
    //does not include courses associated
    em.remove(ins);
  }
  
  @Override
  @Transactional
  public void save(Course theCourse) {
    em.persist(theCourse);
  }
  
  @Override
  public Course findCourseAndReviewsByCourseId(int id) {
    //create query
    TypedQuery<Course> query = em.createQuery(
            "SELECT c FROM Course c "
            + "JOIN FETCH c.review "
            + "WHERE c.id=:data", Course.class);
    
    query.setParameter("data", id);
    
    //execute query
    Course course = query.getSingleResult();
    
    return course;
  }
  
  @Override
  @Transactional
  public void deleteCourseById(int id) {
    //fetch course
    Course course = em.find(Course.class, id);
    
    //delete the course
    em.remove(course);
  }

  @Override
  public Course findCourseAndStudentByCourseId(int id) {
    //create query
    TypedQuery<Course> query = em.createQuery("SELECT c FROM Course c "
                                              + "JOIN FETCH c.students "
                                              + "WHERE c.id=:data", Course.class);
    
    query.setParameter("data", id);
    
    //execute the query
    Course course = query.getSingleResult();
    
    return course;
  }

  @Override
  public Student findStudentAndCourseByStudentId(int id) {
    // create query
    TypedQuery<Student> query = em.createQuery(
        "SELECT s FROM Student s "
        + "JOIN FETCH s.courses "
        + "WHERE s.id=:data", Student.class);
    
    query.setParameter("data", id);
    
    //execute query
    Student student = query.getSingleResult();
    
    return student;
  }
  
  @Override
  @Transactional
  public void update(Student student) {
    em.merge(student);
  }
  
  @Override
  @Transactional
  public void deleteStudentById(int id) {
    //fetch student 
    Student student = em.find(Student.class, id);
    
    if(student != null) {
      //fetch courses
      List<Course> courses = student.getCourses();
      
      //break the association of courses for student
      for(Course c:courses) {
        c.getStudents().remove(student);
      }
    }
    
    em.remove(student);
  }
}
