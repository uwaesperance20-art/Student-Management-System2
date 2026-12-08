package com.sms.Lab1;
import java.util.*;

public class Course {

 private long id;
 private String courseCode, title;
 private int credits;
 private Instructor instructor;
 private final Set<Long> roster=new LinkedHashSet<>();
 public Course(long id,String code,String title,int credits,Instructor instructor){
     this.id=id;
     setCourseCode(code);
     setTitle(title);
     setCredits(credits);
     this.instructor=instructor;
 }
 public long getId(){
     return id;
 }
 public void setId(long v){
     id=v;
 }
 public String getCourseCode(){
     return courseCode;
 }
 public void setCourseCode(String v){
     if(v==null||v.isBlank())throw new IllegalArgumentException("Code required");
     courseCode=v.trim().toUpperCase();
 }
 public String getTitle(){
     return title;
 }
 public void setTitle(String v){
     if(v==null||v.isBlank())throw new IllegalArgumentException("Title required");
     title=v.trim();
 }
 public int getCredits(){
     return credits;
 }
 public void setCredits(int v){
     if(v<1||v>6)throw new IllegalArgumentException("Credits 1-6");
     credits=v;
 }
 public Instructor getInstructor(){
     return instructor;
 }
 public void setInstructor(Instructor v){
     instructor=v;
 }
 public Set<Long> getRoster(){
     return Set.copyOf(roster);
 }
 public void enroll(long id){
     roster.add(id);
 }
 public void remove(long id){
     roster.remove(id);
 }
 public String toString(){
     return "Course{id="+id+"," +
             " code="+courseCode+"," +
             " title="+title+", " +
             "credits="+credits+"," +
             " instructor="+instructor+", " +
             "roster="+roster+"}";
 }
}