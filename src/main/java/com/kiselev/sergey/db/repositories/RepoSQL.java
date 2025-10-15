package com.kiselev.sergey.db.repositories;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

import java.time.LocalDate;

import java.sql.*;

import com.kiselev.sergey.db.model.User;

import org.springframework.stereotype.Component;

@Component
public class RepoSQL implements UserRepos{

    private List<User> users = new ArrayList<>();

    Connection myConn = null;
    Statement myStmt = null;
    ResultSet results;

    private final static String name = "test";
    private final static String user = "root";
    private final static String password = "root";

    private boolean openConnection(){
          try {
              String dbName = "jdbc:mysql://localhost:3306/" + name;
              myConn = DriverManager.getConnection(dbName, user, password);
              myStmt = myConn.createStatement();
          } catch (Exception ex) {
              System.out.println("Failed to open DataBase");
              return false;
          }
          return true;
      }

      private boolean closeConnection(){
            try {
                if (myStmt != null) {
                    myStmt.close();
                }
                if (myConn != null) {
                    myConn.close();
                }
            } catch (Exception ex) {
                System.out.println("Failed to close DataBase");
                return false;
            }
            return true;
      }

  @Override
  public List<User> getUsers(){
    String query = "select * from User";
     List<User> persons = new ArrayList<>();

     if (openConnection()){
         try{
           results = myStmt.executeQuery(query);
           while(results.next()){
             persons.add(new User(
                    Long.parseLong(results.getString(1)),
                    results.getString(2),
                    results.getString(3),
                    results.getString(4),
                    LocalDate.parse(results.getString(5))));
           }
         }catch(Exception ex){
           System.out.println(ex);
         }finally{
           closeConnection();
         }
     }
     return persons;
  }

  @Override
  public Optional<User> getUser(Long id){
    Optional<User> user = Optional.empty();
    if(openConnection()){
      String query = "SELECT * FROM User "
                       + "WHERE ID = " + id;
      try{
        results = myStmt.executeQuery(query);
        while(results.next()){
          user = Optional.of(new User(
                 Long.parseLong(results.getString(1)),
                 results.getString(2),
                 results.getString(3),
                 results.getString(4),
                 LocalDate.parse(results.getString(5))));
        }
      } catch(Exception ex){
        System.out.println(ex);
      } finally{
        closeConnection();
      }
    }
    return user;
  }

  @Override
  public User addUser(User user){
    if (openConnection()){
        String query = "INSERT INTO User VALUES(0, "
                        + "'" + user.getLogin() + "',"
                        + "'" + user.getPassword() + "',"
                        + "'" + user.getName() + "',"
                        + "'" + user.getBirthday().toString() + "')";
        try{
          myStmt.executeUpdate(query);
          return user;
        } catch(Exception ex){
          System.out.println("Error to write DB");
          System.out.println(ex);
        } finally{
          closeConnection();
        }
    }
    return user;
  }

}
