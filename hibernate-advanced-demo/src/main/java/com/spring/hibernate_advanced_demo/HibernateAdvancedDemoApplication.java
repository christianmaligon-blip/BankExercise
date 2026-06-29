package com.spring.hibernate_advanced_demo;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.spring.hibernate_advanced_demo.dao.AppDao;
import com.spring.hibernate_advanced_demo.entity.Course;
import com.spring.hibernate_advanced_demo.entity.Instructor;
import com.spring.hibernate_advanced_demo.entity.InstructorDetail;
import com.spring.hibernate_advanced_demo.entity.Review;
import com.spring.hibernate_advanced_demo.entity.Student;

@SpringBootApplication
public class HibernateAdvancedDemoApplication {
	public static void main(String[] args) {
		SpringApplication.run(HibernateAdvancedDemoApplication.class, args);
	}
	
	@Bean
    CommandLineRunner commandLineRunner(AppDao app) {
      return runner -> {
//        createInstructor(app);
//        findInstructor(app);
//        deleteInstructor(app);
//        findInstructorDetail(app);
//        deleteInstructorDetail(app);
//        createInstructorWithCourses(app);
//        findInstructorWithCourses(app);
//        findCoursesForInstructor(app);
//        findInstructorWithCoursesJoinFetch(app);
//        updateInstructor(app);
//        deleteInstructorOnly(app);
//        createCourseAndReviews(app);
//        retrieveCourseAndReviews(app);
//        deleteCourseAndReviews(app);
//        createCourseAndStudents(app);
//        findCourseAndStudents(app);
//        findStudentAndCourses(app);
//        addMoreCoursesForStudent(app);
//        deleteCourseById(app);
//        deleteStudent(app);
      };
    }

	private void createInstructor(AppDao app) {
	  //
	  Instructor ins = new Instructor("Johnny", "Makasasala", "johnny.makasasala@example.com");
	  
	  InstructorDetail deets = new InstructorDetail("Astronomy", "Exploring");
	  
	  //
	  ins.setInstructorDeets(deets);
	  
	  //
	  app.save(ins);
	}
	
	private void findInstructor(AppDao app) {
	  int id = 1;
	  
	  Instructor ins = app.findInstructorById(id);
	  
	  System.out.println("Instructor: " + ins);
	  System.out.println("Details: " + ins.getInstructorDeets());
	}
	
	private void deleteInstructor(AppDao app) {
	  int id = 1;
	  System.out.println("Delete id: " + id);
	  
	  app.deleteInstructorId(id);
	  System.out.println("Deleted successfully");
	}
	
	private void findInstructorDetail(AppDao app) {
	  //fetch instructor detail
	  int id = 1;
	  InstructorDetail inDeets = app.findInstructorDetailById(id);
	  
	  //print instructor
	  System.out.println("Details: " + inDeets);
	  
	  //print the associated instructor
	  System.out.println("Instructor: " + inDeets.getInstructor());
	}
	
	private void deleteInstructorDetail(AppDao app) {
	  int id = 1;
	  System.out.println("Delete id: " + id);
	  
	  app.deleteInstructorDetail(id);
	  System.out.println("Deleted successfully!");
	}
	
	private void createInstructorWithCourses(AppDao app) {
	  //create instructor and details
	  Instructor ins = new Instructor("Bula", "Lord", "bula.lord@example.com");
	  
	  InstructorDetail deets = new InstructorDetail("Bulalo", "Sucking");
	  
	  //add details to instructor
	  ins.setInstructorDeets(deets);
	  
	  //create courses
	  Course course1 = new Course("Culinary arts");
	  Course course2 = new Course("Sample");
	  
	  //add courses to instructor
	  ins.add(course1);
	  ins.add(course2);
	  
	  //save the instructor
	  System.out.println("Courses saved: " + ins.getCourse());
	  app.save(ins);
	}
	
	private void findInstructorWithCourses(AppDao app) {
	  int id = 6;
	  
	  System.out.println("Find instructor by id: " + id);
	  
	  Instructor ins = app.findInstructorById(id);
	  
	  System.out.println("Instructor: " + ins);
	  System.out.println("Courses: " + ins.getCourse());
	}
	
	private void findCoursesForInstructor(AppDao app) {
	  int id = 6;
	  
	  //find instructor
	  System.out.println("Find instructor id: " + id);
	  Instructor ins = app.findInstructorById(id);
	  
	  System.out.println("Instructor: " + ins);
	  
	  //find courses for instructor
	  System.out.println("Courses from id: " + id);
	  List<Course> courses = app.findCourseByInstructorId(id);
	  
	  //associate the object
	  ins.setCourse(courses);
	  
	  //get the access
	  System.out.println(ins.getCourse());
	}
	
	private void findInstructorWithCoursesJoinFetch(AppDao app) {
	  int id = 6;
	  System.out.println("Find instructor id: " + id);
	  
	  Instructor ins = app.findInstructorByIdJoinFetch(id);
	  
	  System.out.println("Instructor: " + ins);
	  System.out.println("Courses: " + ins.getCourse());
	}
	
	private void updateInstructor(AppDao app) {
	  int id = 6;
	  
	  System.out.println("Find instructor id: " + id);
	  
	  Instructor ins = app.findInstructorById(id);
	  
	  //change instructor's last name
	  ins.setLastName("Pepito");
	  
	  //update the data
	  System.out.println("Updated! ");
	  app.update(ins);
	}
	
	private void deleteInstructorOnly(AppDao app) {
	  int id = 6;
	  System.out.println("Delete instructor: " + id);
	  
	  app.deleteInstructorById(id);
	  System.out.println("Deleted successfully!");
	}
	
	private void createCourseAndReviews(AppDao app) {
	  //create a course
	  Course course = new Course("ACTION Training");
	  
	  //add some reviews
	  course.addReview(new Review("This is pretty good!!!"));
	  course.addReview(new Review("Noice"));
	  course.addReview(new Review("Gooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooooood"));
	  
	  //save the course
	  System.out.println("Course saved!");
	  app.save(course);
	}
	
	private void retrieveCourseAndReviews(AppDao app) {
	  int id = 5;
	  System.out.println("Get course and reviews from id: " + id);
	  
	  //get the course and reviews
	  Course course = app.findCourseAndReviewsByCourseId(id);
	  
	  //print the course
	  System.out.println(course);
	  
	  //print the reviews
	  System.out.println(course.getReview());
	}
	
	private void deleteCourseAndReviews(AppDao app) {
	  int id = 6;
	  System.out.println("Delete course: " + id);
	  
	  app.deleteCourseById(id);
	  System.out.println("Deleted successfully!");
	}
	
	private void createCourseAndStudents(AppDao app) {
	  //create a course
	  Course course = new Course("Speedrunning assembly code in 1 hour");
	  
	  //create the students
	  Student stud1 = new Student("Jose", "Rizal Smith", "joserizal.smith@example.com");
	  Student stud2 = new Student("Emee", "Pinkylvs", "emee.pinkylvs@exampe.com");
	  
	  //add student to the course
	  course.addStudent(stud1);
	  course.addStudent(stud2);
	  
	  //save the course and associated students
	  app.save(course);
	  System.out.println("Successfully enrolled");
	}
	
	private void findCourseAndStudents(AppDao app) {
	  int id = 7;
	  
	  Course course = app.findCourseAndStudentByCourseId(id);
	  
	  System.out.println("Course: " + course);
	  System.out.println("Students: " + course.getStudents());
	}
	
	private void findStudentAndCourses(AppDao app) {
	  int id = 14;
	  Student student = app.findStudentAndCourseByStudentId(id);
	  
	  System.out.println("Student: " + student);
	  System.out.println("Courses: " + student.getCourses());
	}
	
	private void addMoreCoursesForStudent(AppDao app) {
	  int id = 14;
	  Student student = app.findStudentAndCourseByStudentId(id);
	  
	  Course course1 = new Course("How to vibecode");
	  Course course2 = new Course("How AI will replace software developers");
	  Course course3 = new Course("How to beg in the street if you lose your job");
	  
	  student.addCourse(course1);
	  student.addCourse(course2);
	  student.addCourse(course3);
	  
	  System.out.println("Successfully enrolled to new courses!");
	  
	  app.update(student);
	}
	
	private void deleteCourseById(AppDao app) {
	  int id = 10;
	  System.out.println("Delete course: " + id);
	  
	  app.deleteCourseById(id);
	  System.out.println("Deleted successfully!");
	}
	
	private void deleteStudent(AppDao app) {
	  int id = 11;
	  System.out.println("Delete student: " + id);
	  
	  app.deleteStudentById(id);
	  System.out.println("Deleted successfully!");
	}
}
