package com.sms.Lab1;
public class UndergraduateStudent extends Student {
 public UndergraduateStudent(long id,String n,String e,double g){
     super(id,n,e,g);
 }
 public double calculateGPA(){
     return Math.round(getGpa()*100.0)/100.0;
 }
 public String getStudentType(){
     return "UNDERGRADUATE";
 }
 public String toString(){
     return "UndergraduateStudent{"+super.toString()+"," +
             " GPA="+calculateGPA()+"}";
 }
}