package kiselev.sergey.db;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import com.kiselev.sergey.db.repositories.UserRepos;
import com.kiselev.sergey.db.repositories.RepoSQL;

import com.kiselev.sergey.db.model.User;

import java.time.LocalDate;


public class DBTest{
  @Test
  public void myFirstTest() {
      //   UserRepos repo = new RepoSQL();
      //   //repo.addUser(new User(0L,"login","password","name",LocalDate.of(1985,8,10)));
      //   //for (User user : repo.getUsers())
      // //    System.out.println(user);
      // System.out.println(repo.getUser(1L));
      // System.out.println(repo.getUser(2L));
      // System.out.println(repo.getUser(3L));
      // System.out.println(repo.getUser(10L));
  }
}
