package org.example.secondVersion.repository;

import java.util.Scanner;

public interface UserDAO {

//  Methods
  void menu(Scanner sc);
  void addUser(Scanner sc);
  void editUser(Scanner sc);
  void deleteUser(Scanner sc);
  void getAllusers();
}
