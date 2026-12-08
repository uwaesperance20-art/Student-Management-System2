package com.sms.Lab2;
import com.sms.db.Database; import java.sql.*; import java.util.*;
public class CourseDAO {
 public long insert(String code,String title,int credits,Long instructorId)throws SQLException{
     String q="INSERT INTO courses(" +
             "course_code," +
             "title," +
             "credits,i" +
             "nstructor_id) " +
             "VALUES(?,?,?,?) RETURNING course_id";
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement(q)){
         p.setString(1,code);
         p.setString(2,title);
         p.setInt(3,credits);
         if(instructorId==null)p.setNull(4,Types.BIGINT);
         else p.setLong(4,instructorId);
         try(ResultSet r=p.executeQuery()){
             r.next();return r.getLong(1);
         }
     }
 }
 public List<String> findAll()throws SQLException{
     List<String>a=new ArrayList<>();
     String q="SELECT c.course_id,c.course_code,c.title,c.credits,i.full_name FROM courses c LEFT JOIN instructors i ON c.instructor_id=i.instructor_id ORDER BY c.course_id";
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement(q);
         ResultSet r=p.executeQuery()){
         while(r.next())a.add(
                 r.getLong(1)+" | "+r.getString(2)+" | "
                         +r.getString(3)+" | credits "
                         +r.getInt(4)+" | instructor "+
                         r.getString(5));}return a;
 }
 public boolean delete(long id)throws SQLException{
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement("DELETE FROM courses WHERE course_id=?")){
         p.setLong(1,id);return p.executeUpdate()==1;
     }
 }
}