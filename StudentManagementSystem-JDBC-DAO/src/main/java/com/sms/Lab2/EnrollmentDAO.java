package com.sms.Lab2;
import com.sms.db.Database; import java.sql.*; import java.util.*;
public class EnrollmentDAO {

 public long enroll(long student,long course)throws SQLException{
     String q="INSERT INTO enrollments(student_id,course_id) VALUES(?,?) RETURNING enrollment_id";
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement(q)){
         p.setLong(1,student);p.setLong(2,course);
         try(ResultSet r=p.executeQuery()){r.next();
             return r.getLong(1);
         }
     }
 }
 public boolean updateStatus(long id,String status)throws SQLException{
     if(!Set.of("ENROLLED","COMPLETED","DROPPED")
             .contains(status
                     .toUpperCase()))throw new IllegalArgumentException("Invalid status");
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement("UPDATE enrollments SET status=? WHERE enrollment_id=?")){
         p.setString(1,status.toUpperCase());
         p.setLong(2,id);
         return p.executeUpdate()==1;
     }
 }
 public boolean remove(long student,long course)throws SQLException{
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement("DELETE FROM enrollments WHERE student_id=? AND course_id=?")){
         p.setLong(1,student);
         p.setLong(2,course);
         return p.executeUpdate()==1;
     }
 }
 public List<String> studentCourseJoin()throws SQLException{List<String>a=new ArrayList<>();
     String q="SELECT s.student_id,s.first_name,s.last_name,c.course_code,c.title,e.status " +
             "FROM students s LEFT JOIN enrollments e ON s.student_id=e.student_id LEFT JOIN courses c " +
             "ON e.course_id=c.course_id ORDER BY s.student_id";
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement(q);
         ResultSet r=p.executeQuery()){while(r.next()){String course=r.getString("course_code")==null?"No courses":
             r.getString("course_code")+" "+r.getString("title")+" ("+r.getString("status")+")";
             a.add(r.getLong(1)+" | "+r.getString(2)+" "+r.getString(3)+" | "+course);
         }
     }
     return a;
 }
}