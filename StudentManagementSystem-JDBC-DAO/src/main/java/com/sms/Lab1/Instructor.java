package com.sms.Lab1;
public class Instructor extends Person {
 private String department;

 public Instructor(long id,String n,String e,String d){
     super(id,n,e);setDepartment(d);}
 public String getDepartment(){return department;} public void setDepartment(String d){if(d==null||d.isBlank())throw new IllegalArgumentException("Department required");department=d.trim();}
 public String toString(){return "Instructor{"+super.toString()+", department="+department+"}";}
}