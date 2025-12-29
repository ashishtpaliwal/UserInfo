package User.UserInfo.Service;

import java.util.List;
import java.util.Optional;

import User.UserInfo.Entity.User;

public interface UserService {

	List<User> getAllUser();
	User getUserById(Long id);
    User createUser(User user);
    User updateUser (Long Id, User user);
	void deleteUser (Long id);
	
	List<User>searchbyname(String firstName, String lastName);
	
}
