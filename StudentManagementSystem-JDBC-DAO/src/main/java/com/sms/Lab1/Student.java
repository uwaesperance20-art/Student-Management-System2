package com.sms.Lab1;
public abstract class Student extends Person {

    private double gpa;

 protected Student(long id,String n,String e,double g){
     super(id,n,e);
     setGpa(g);
 }
 public double getGpa(){
     return gpa;
 }
 public void setGpa(double g){
     if(g<0||g>4)throw new IllegalArgumentException("GPA must be 0-4");
     gpa=g;
 }
 public abstract double calculateGPA();
 public abstract String getStudentType();
}