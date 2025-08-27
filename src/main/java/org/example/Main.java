package org.example;

import org.example.firstVersion.model.User;
import org.example.firstVersion.service.IMPUserData;
import org.example.firstVersion.service.IuserData;

import java.util.Date;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    IuserData userIMP = new IMPUserData();

//    creating users
    User u1 = new User("cabr4");
    User u2 = new User("cabr44");
    User u3 = new User("cabr444");
    User u4 = new User("cabr4444");
    User u5 = new User("cabrita");
    User u6 = new User("Daniel", "Rodriguez", "cabr4", "3172558122",
        "asdasdas@asdasd.com", new Date(), new Date());


//    Adding users to the list
    userIMP.addUser(u1);
    userIMP.addUser(u2);
    userIMP.addUser(u3);
    userIMP.addUser(u4);
    userIMP.addUser(u5);
    userIMP.addUser(u6);

//    Print all users
    userIMP.getAllusers();

//    Edit users
    System.out.println("Edit user by id");
    System.out.println("Please enter the id of the user: ");
    int option = sc.nextInt();
    userIMP.editUser(option);

//    Delete users
    System.out.println("*** Delete users ***");
    userIMP.deleteUser(4);
    System.out.println("Again print the users but without the user 4");
    userIMP.getAllusers();

  }
}