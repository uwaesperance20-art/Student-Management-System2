package com.sms.Lab1;
public class GraduateStudent extends Student {

 public GraduateStudent(long id,String n,String e,double g){
     super(id,n,e,g);
 }
 public double calculateGPA(){
     return Math.round(getGpa()*1000.0)/1000.0;
 }
 public String getStudentType(){
     return "GRADUATE";
 }
 public String toString(){
     return "GraduateStudent{"+super.toString()+", GPA="+calculateGPA()+"}";
 }
}