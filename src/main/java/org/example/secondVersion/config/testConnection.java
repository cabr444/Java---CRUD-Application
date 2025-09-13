package org.example.secondVersion.config;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class testConnection {
  public static void main(String[] args) {

    DbConnection db = new DbConnection();
    Connection con = db.getConnection();

    if (con != null){
      System.out.println("connection successfully !");

      try (Statement stmt = con.createStatement()) {
        ResultSet rs = stmt.executeQuery("SHOW TABLES");

        System.out.println("Tables in the db: ");
        while (rs.next()) {
          System.out.println(" - " + rs.getString(1));
        }

      }catch (Exception e){
        e.printStackTrace();
      }
    } else {
      System.out.println("Connection failed");
    }
  }
}
