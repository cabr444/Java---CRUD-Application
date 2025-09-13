package org.example.secondVersion.config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
  private Connection con;
  public DbConnection(){
    try{
      Class.forName("com.mysql.cj.jdbc.Driver");
      con= DriverManager.getConnection(
          "jdbc:mysql://localhost:3306/crudapp?useSSL=false&serverTimezone=UTC","root","");
    } catch (Exception e){
      e.printStackTrace();
    }
  }

  public Connection getConnection(){
    return con;
  }
}
