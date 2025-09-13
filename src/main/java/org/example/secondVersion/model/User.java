package org.example.secondVersion.model;

import java.util.Date;

public class User extends Person{

  private static int userCounter = 0;
  private int idUser;
  private String userName;

  public User() {
    this.idUser = ++userCounter;
  }

  public User (String userName){
    this(); // this add the userCounter
    this.userName = userName;
  }

  public User(String name, String lastName, String userName,
              String phone, String email, Date purchaseDate, Date finalDate){
    super(name,lastName, phone, email, purchaseDate, finalDate);
    this.idUser = ++userCounter;
    this.userName = userName;
  }

  public int getIdUser() {
    return idUser;
  }

  public String getUserName() {
    return userName;
  }

  public void setUserName(String userName) {
    this.userName = userName;
  }

  @Override
  public String toString() {
    return "User{" +
        "id user : " + idUser +
        " userName='" + userName + '\'' +
        '}' + super.toString();
  }
}
