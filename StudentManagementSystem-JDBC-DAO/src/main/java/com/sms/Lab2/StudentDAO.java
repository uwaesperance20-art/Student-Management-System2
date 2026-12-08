package com.sms.Lab2;
import com.sms.db.Database; import com.sms.Lab1.*; import java.sql.*; import java.util.*;
public class StudentDAO {

 private Student map(ResultSet r)throws SQLException{
     String n=r.getString("first_name")+" "
             +r.getString("last_name");
     long id=r.getLong("student_id");
     String e=r.getString("email");
     double g=r.getDouble("gpa");
     return "GRADUATE".equals(r.getString("student_type"))?
             new GraduateStudent(id,n,e,g):
             new UndergraduateStudent(id,n,e,g);
 }
 private String[] names(String n){
     String t=n.trim();
     int i=t.indexOf(' ');
     return i<0?new String[]{t,""
     }:
             new String[]{t.substring(0,i),t.substring(i+1)};
 }
 public long insert(Student s)throws SQLException{
     String[] n=names(s.getFullName());
     String q="INSERT INTO students(first_name,last_name,email,student_type,gpa) VALUES(?,?,?,?,?) RETURNING student_id";
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement(q)){
         p.setString(1,n[0]);
         p.setString(2,n[1]);
         p.setString(3,s.getEmail());
         p.setString(4,s.getStudentType());
         p.setDouble(5,s.calculateGPA());
         try(ResultSet r=p.executeQuery()){r.next();
             return r.getLong(1);
         }
     }
 }
 public List<Student> findAll()throws SQLException{
     List<Student> a=new ArrayList<>();
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement("SELECT * FROM students ORDER BY student_id");
         ResultSet r=p.executeQuery()){
         while(r.next())a.add(map(r));
     }
     return a;
 }
 public boolean update(long id,Student s)throws SQLException{
     String[] n=names(s.getFullName());
     String q="UPDATE students SET first_name=?,last_name=?,email=?,student_type=?,gpa=?" +
             " WHERE student_id=?";
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement(q)){
         p.setString(1,n[0]);
         p.setString(2,n[1]);
         p.setString(3,s.getEmail());
         p.setString(4,s.getStudentType());
         p.setDouble(5,s.calculateGPA());
         p.setLong(6,id);
         return p.executeUpdate()==1;
     }
 }
 public boolean delete(long id)throws SQLException{
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement("DELETE FROM students WHERE student_id=?")){
         p.setLong(1,id);return p.executeUpdate()==1;
     }
 }
}