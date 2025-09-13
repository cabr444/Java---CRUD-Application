package org.example;

import org.example.secondVersion.repository.UserDAOImp;
import org.example.secondVersion.repository.UserDAO;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    UserDAO userIMP = new UserDAOImp();

    userIMP.menu(sc);
  }
}