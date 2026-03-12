
package com.course.service;

import com.course.model.Course;
import com.course.model.Student;
import com.course.exception.*;

import java.io.*;
import java.util.*;

public class CourseService {

    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course c){
        courses.add(c);
    }

    public void enrollStudent(int courseId, Student s) throws CourseFullException, CourseNotFoundException, DuplicateEnrollmentException {
        Course course = null;

        for(Course c : courses){
            if(c.getCourseId() == courseId){
                course = c;
                break;
            }
        }

        if(course == null){
            throw new CourseNotFoundException("Course not found");
        }

        for(Student st : course.getEnrolledStudents()){
            if(st.getStudentId() == s.getStudentId()){
                throw new DuplicateEnrollmentException("Student already enrolled");
            }
        }

        if(course.getEnrolledStudents().size() >= course.getMaxSeats()){
            throw new CourseFullException("Course is full");
        }

        course.addStudent(s);
        saveEnrollment(courseId, s);
    }

    private void saveEnrollment(int courseId, Student s){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("courses.txt", true))){
            bw.write(courseId + "," + s.getStudentId() + "," + s.getStudentName());
            bw.newLine();
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public void viewCourses(){
        for(Course c : courses){
            c.display();
            System.out.println("--------------------");
        }
    }

    public void readEnrollments(){
        try(BufferedReader br = new BufferedReader(new FileReader("courses.txt"))){
            String line;
            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
