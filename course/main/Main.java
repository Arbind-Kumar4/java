
package com.course.main;

import com.course.model.*;
import com.course.service.CourseService;
import com.course.exception.*;

public class Main {
    public static void main(String[] args){

        CourseService service = new CourseService();

        Course c1 = new Course(101, "Java Programming", 2);
        Course c2 = new Course(102, "Data Structures", 2);

        service.addCourse(c1);
        service.addCourse(c2);

        try{
            Student s1 = new Student(1,"Arbind");
            Student s2 = new Student(2,"Rahul");
            Student s3 = new Student(3,"Aman");

            service.enrollStudent(101,s1);
            service.enrollStudent(101,s2);
            service.enrollStudent(101,s3);

        }catch(CourseFullException | CourseNotFoundException | DuplicateEnrollmentException e){
            System.out.println(e.getMessage());
        }

        service.viewCourses();
        service.readEnrollments();
    }
}
