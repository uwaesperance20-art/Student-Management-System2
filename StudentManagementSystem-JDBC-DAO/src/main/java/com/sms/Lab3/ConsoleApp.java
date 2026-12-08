package com.sms.Lab3;
import com.sms.Lab2.*; import com.sms.Lab1.*; import java.util.*; import java.sql.*;
public class ConsoleApp {

 private final Scanner in= new Scanner(System.in);
 private final StudentDAO students=new StudentDAO();

 private final CourseDAO courses=new CourseDAO();

 private final InstructorDAO instructors=new InstructorDAO();

 private final EnrollmentDAO enrollments=new EnrollmentDAO();
 public void run(){
     boolean go=true;while(go){
         System.out.println("******STUDENT MANAGEMENT SYSTEM *******" +
                 "\n1 Add student" +
                 "\n2 List students" +
                 "\n3 Update student" +
                 "\n4 Delete student" +
                 "\n5 Add instructor" +
                 "\n6 Add course" +
                 "\n7 List courses" +
                 "\n8 Enroll student" +
                 "\n9 Update enrollment status" +
                 "\n10 Remove enrollment" +
                 "\n11 Students and courses JOIN" +
                 "\n0 Exit");

         String op=in.nextLine().trim();
         try{switch(op){
             case "1"->add();
             case "2"->students.findAll().forEach(System.out::println);
             case "3"->update();
             case "4"->System.out.println(students.delete(num("Student ID: "))?"Deleted":"Not found");
             case "5"->instructor();
             case "6"->course();
             case "7"->courses.findAll().forEach(System.out::println);
             case "8"->System.out.println("Enrollment ID: "+enrollments
                     .enroll(num("Student ID: "),num("Course ID: ")));
             case "9"->System.out.println(enrollments.updateStatus(num("Enrollment ID: "),
                     ask("Status: "))?"Updated":"Not found");
             case "10"->System.out.println(enrollments.remove(num("Student ID: "),
                     num("Course ID: "))?"Removed":"Not found");
             case "11"->enrollments.studentCourseJoin().forEach(System.out::println);
             case "0"->go=false;default->System.out.println("Choose 0-11");
         }
         }
         catch(SQLException e){
             System.out.println("Database error: "+e.getMessage());
         }
         catch(IllegalArgumentException e){
             System.out.println("Input error: "+e.getMessage());
         }
         catch(Exception e){System.out.println("Operation failed: "+e.getMessage());
         }
     }
 }
 private String ask(String s){
     System.out.print(s);return in.nextLine().trim();
 }
 private long num(String s){try{
     return Long.parseLong(ask(s));
 }
 catch(NumberFormatException e){
     throw new IllegalArgumentException("Enter a whole number.");
 }
 }
 private double decimal(String s){
     try{
         return Double.parseDouble(ask(s));
     }
     catch(NumberFormatException e){
         throw new IllegalArgumentException("Enter a valid GPA.");
     }
 }
 private Student make(long id){
     String t=ask("Type U undergraduate / G graduate: ");String n=ask("Full name: ");String e=ask("Email: ");
     double g=decimal("GPA 0-4: ");
     return t.equalsIgnoreCase("G")?
             new GraduateStudent(id,n,e,g):
             new UndergraduateStudent(id,n,e,g);}
 private void add()throws SQLException{
     Student s=make(0);System.out.println("Saved student ID "+students.insert(s));
 }
 private void update()throws SQLException{
     long id=num("Student ID: ");
     System.out.println(students.update(id,make(id))?"Updated":"Not found");
 }
 private void instructor()throws SQLException{
     System.out.println("Instructor ID "+instructors
             .insert(ask("Name: "),ask("Email: "),ask("Department: ")));
 }
 private void course()throws SQLException{
     String code=ask("Course code: "),
             title=ask("Title: ");int credits=(int)num("Credits 1-6: ");
             String v=ask("Instructor ID (blank for none): ");
             Long instructor=v.isBlank()?null:Long.valueOf(v);
             System.out.println("Course ID "+courses.insert(code,title,credits,instructor));
 }
}