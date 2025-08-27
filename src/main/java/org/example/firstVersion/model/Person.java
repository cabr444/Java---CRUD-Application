package org.example.firstVersion.model;

import java.util.Date;

public class Person {
  private String name,
      lastName,
      phone,
      email;
  private Date purchaseDate,
      finalDate;

  // Empty constructor
  public Person (){

  }

  //Parameters constructor
  public Person (String name, String lastName, String phone,
                 String email, Date purchaseDate, Date finalDate){
    this.name = name;
    this.lastName = lastName;
    this.phone = phone;
    this.email = email;
    this.purchaseDate = purchaseDate;
    this.finalDate = finalDate;
  }

  // Getters and setters
  public String getName(){
    return name;
  }

  public void setName (String name){
    this.name = name;
  }

  public String getLastName(){
    return lastName;
  }

  public void setLastName(String lastName){
    this.lastName = lastName;
  }

  public String getPhone (){
    return phone;
  }

  public void setPhone(String phone){
    this.phone = phone;
  }

  public String getEmail(){
    return email;
  }

  public void setEmail (String email){
    this.email = email;
  }

  public Date getPurchaseDate(){
    return purchaseDate;
  }

  public void  setPurchaseDate (Date purchaseDate){
    this.purchaseDate = purchaseDate;
  }

  public Date getFinalDate (){
    return finalDate;
  }

  public void setFinalDate (Date finalDate){
    this.finalDate = finalDate;
  }

  //toString Method

  @Override
  public String toString() {
    return "Person{" +
        "name='" + name + '\'' +
        ", userName='" + lastName + '\'' +
        ", phone='" + phone + '\'' +
        ", email='" + email + '\'' +
        ", purchaseDate=" + purchaseDate +
        ", finalDate=" + finalDate +
        '}';
  }
}
