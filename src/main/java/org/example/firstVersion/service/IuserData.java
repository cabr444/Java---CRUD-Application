package org.example.firstVersion.service;

import org.example.firstVersion.model.Person;
import org.example.firstVersion.model.User;

import java.util.ArrayList;
import java.util.List;

public interface IuserData {

  List <Person> people = new ArrayList<>();

//  Methods
  void addUser(User user);
  void editUser(int idUser);
  void deleteUser(int idUser);
  void getAllusers();
}
