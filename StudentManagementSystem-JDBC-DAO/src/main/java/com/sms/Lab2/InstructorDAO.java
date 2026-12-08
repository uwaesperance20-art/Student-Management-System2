package com.sms.Lab2;
import com.sms.db.Database; import java.sql.*;
public class InstructorDAO {
 public long insert(String name,String email,String department)throws SQLException{
     String q="INSERT INTO instructors(full_name,email,department) VALUES(?,?,?) RETURNING instructor_id";
     try(Connection c=Database.connect();
         PreparedStatement p=c.prepareStatement(q)){p.setString(1,name);
         p.setString(2,email);
         p.setString(3,department);try(ResultSet r=p.executeQuery()){r.next();
             return r.getLong(1);
         }

     }
 }
}