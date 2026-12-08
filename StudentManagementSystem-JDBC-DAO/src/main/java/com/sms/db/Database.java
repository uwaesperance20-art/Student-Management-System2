package com.sms.db;
import java.sql.*;
public final class Database {
 private Database(){}
 public static Connection connect() throws SQLException {
  String url=System.getenv().getOrDefault("DB_URL","jdbc:postgresql://localhost:5432/student_management_db");
  String user=System.getenv().getOrDefault("DB_USER","postgres");
  String pass=System.getenv().getOrDefault("DB_PASSWORD","123");
  if(pass.isBlank())throw new SQLException("Set DB_PASSWORD in your environment or IntelliJ Run Configuration.");
  return DriverManager.getConnection(url,user,pass);
 }
}