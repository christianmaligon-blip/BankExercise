package com.spring.hibernate_advanced_demo.dao;

import java.util.List;

import com.spring.hibernate_advanced_demo.entity.Course;
import com.spring.hibernate_advanced_demo.entity.Instructor;
import com.spring.hibernate_advanced_demo.entity.InstructorDetail;
import com.spring.hibernate_advanced_demo.entity.Student;

public interface AppDao {
  void save(Instructor theInstructor);
  Instructor findInstructorById(int id);
  void deleteInstructorId(int id);
  InstructorDetail findInstructorDetailById(int id);
  void deleteInstructorDetail(int id);
  List<Course> findCourseByInstructorId(int id);
  Instructor findInstructorByIdJoinFetch(int id);
  void update(Instructor theInstructor);
  void deleteInstructorById(int id);
  void save(Course theCourse);
  Course findCourseAndReviewsByCourseId(int id);
  void deleteCourseById(int id);
  Course findCourseAndStudentByCourseId(int id);
  Student findStudentAndCourseByStudentId(int id);
  void update(Student student);
  void deleteStudentById(int id);
}
