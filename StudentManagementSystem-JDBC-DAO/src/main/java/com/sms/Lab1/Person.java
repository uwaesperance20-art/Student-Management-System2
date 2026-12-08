package com.sms.Lab1;
public abstract class Person {
 private long id;
 private String fullName;
         private String email;

 protected Person(long id,String fullName,String email){
     this.id=id;
     setFullName(fullName);
     setEmail(email);
 }
 public long getId(){
     return id;
 }
 public void setId(long id){
     this.id=id;
 }
 public String getFullName(){
     return fullName;
 }
 public void setFullName(String v){
     if(v==null||v.isBlank())throw new IllegalArgumentException("Name required");
     fullName=v.trim();
 }
 public String getEmail(){return email;
 }
 public void setEmail(String v){
     if(v==null||!v.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))throw new IllegalArgumentException("Valid email required");
     email=v.trim().toLowerCase();
 }
 public String toString(){return "id="+id+"," +
         " name="+fullName+"," +
         " email="+email;
 }
}