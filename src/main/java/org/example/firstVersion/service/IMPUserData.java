package org.example.firstVersion.service;

import org.example.firstVersion.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class IMPUserData implements IuserData {

  List<User> users = new ArrayList<>();
  Scanner sc = new Scanner(System.in);

  @Override
  public void addUser(User user) {
    users.add(user);
  }

  @Override
  public void editUser(int idUser) {
    boolean found = false;
    for (User u : users) {
      if (u.getIdUser() == idUser) {
        System.out.println("The user has been found successfully");
        System.out.println(u);
        System.out.println("Example edit by name:");
        String newname;
        System.out.println("Please enter the new name: ");
        newname = sc.nextLine();
        u.setName(newname);
        System.out.println(u);
        found = true;
      }
    }
    if (!found) {
      System.out.println("The user not has been found");
    }
  }

  @Override
  public void deleteUser(int idUser) {
    boolean found = false;
    for (User u : users) {
      if (u.getIdUser() == idUser) {
        found = true;
        System.out.println("This user was remove: ");
        System.out.println(u+"\n");
        users.remove(u);
      }
    }
    if (!found)
    System.out.println("The user has not found !");
  }

  @Override
  public void getAllusers() {
    for (User u : users) {
      System.out.println(u);
    }
  }
}
