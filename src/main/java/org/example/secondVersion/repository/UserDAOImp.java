package org.example.secondVersion.repository;

import org.example.secondVersion.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class UserDAOImp implements UserDAO {

  private static final String INSERT_USER_SQL = "INSERT INTO users (idUser, userName) " +
      "VALUES (?, ?)";

  List<User> users = new ArrayList<>();
  Scanner sc = new Scanner(System.in);

  @Override
  public void addUser(Scanner sc) {
    System.out.println("\n *** Add User *** \n");
    System.out.println("Please enter the new userName: ");
    String userName = sc.next();
    User user = new User(userName);
    users.add(user);
  }

  @Override
  public void editUser(Scanner sc) {
    System.out.println("\n *** Edit User *** \n");
    System.out.println("Please enter the user id: ");
    int idUser = sc.nextInt();
    boolean found = false;
    for (User u : users) {
      if (u.getIdUser() == idUser) {
        System.out.println("The user has been found successfully:");
        System.out.println(u + "\n");
        System.out.println("Example edit by userName:");
        String userName;
        System.out.println("Please enter the new userName: ");
        userName = sc.next();
        u.setUserName(userName);
        System.out.println(u);
        found = true;
      }
    }
    if (!found) {
      System.out.println("The user not has been found");
    }
  }

  @Override
  public void deleteUser(Scanner sc) {
    System.out.println("\n *** Delete User *** \n");
    System.out.println("Please enter the user id to delete: ");
    int idUser = sc.nextInt();
    boolean found = false;

    Iterator<User> it = users.iterator();
    while (it.hasNext()){
      User u = it.next();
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
    if (users.isEmpty()){
      System.out.println("The list is empty");
    }else
    System.out.println("\n *** Stored Users *** \n");
    for (User u : users) {
      System.out.println(u);
    }
  }

  @Override
  public void menu(Scanner sc) {
    int option;

    do{
      System.out.println("\n *** Aplication menu *** \n");
      System.out.println("Please enter the option: \n" +
        "1. See all users\n" +
        "2. Add user\n" +
        "3. Edit user\n" +
        "4. Delete user\n" +
        "5. Press 0 to exit");

    option = sc.nextInt();

      switch (option) {
        case 1 -> getAllusers();
        case 2 -> addUser(sc);
        case 3 -> editUser(sc);
        case 4 -> deleteUser(sc);
        case 0 -> System.out.println("See you soon...");
        default -> System.out.println("Error");
      }
    } while (option !=0);
  }
}
