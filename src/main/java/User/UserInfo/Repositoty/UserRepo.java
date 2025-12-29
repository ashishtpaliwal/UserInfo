package User.UserInfo.Repositoty;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import User.UserInfo.Entity.User;
import java.util.List;


@Repository
public interface UserRepo extends JpaRepository<User, Long> {

	List<User> findByfirstNameIgnoreCase(String firstName);

	List<User> findByLastNameIgnoreCase(String lastName);

	List<User> findByFirstNameAndLastNameIgnoreCase(String firstName, String lastName);
	
	
	 
}
