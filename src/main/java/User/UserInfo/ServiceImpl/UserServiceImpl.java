package User.UserInfo.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import User.UserInfo.Entity.User;
import User.UserInfo.Exception.UserNotFound;
import User.UserInfo.Repositoty.UserRepo;
import User.UserInfo.Service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepo userRepo;
	
	public UserServiceImpl(UserRepo userRepo) {
		this.userRepo = userRepo;
		
	}
	
	@Override
	public List<User> getAllUser() {
		return userRepo.findAll();
	}

	@Override
	public User getUserById(Long id) {
	    return userRepo.findById(id)
	        .orElseThrow(() -> new UserNotFound("User not found with id: " + id));
	}
	
	@Override
	public User createUser(User user) {
        return userRepo.save(user);
    }

	
	@Override
	public void deleteUser(Long id) {
	userRepo.delete(getUserById(id));	
	}

	@Override
	public User updateUser(Long id, User user) {
		User UpdatedUser = getUserById(id);
		UpdatedUser.setFirstName(user.getFirstName());
		UpdatedUser.setLastName(user.getLastName());
		UpdatedUser.setEmail(user.getEmail());
		UpdatedUser.setMobileNumber(user.getMobileNumber());
		UpdatedUser.setAddressLine(user.getAddressLine());
		UpdatedUser.setCity(user.getCity());

		return userRepo.save(UpdatedUser);
	}

	@Override
	public List<User> searchbyname(String firstName, String lastName) {
		
			List<User>users;
		    if (firstName != null && lastName != null) {
		       users = userRepo.findByFirstNameAndLastNameIgnoreCase(firstName, lastName);
		    }
		    else  if (firstName != null) {
		      users =  userRepo.findByfirstNameIgnoreCase(firstName);
		    }
		    else if (lastName != null) {
		       users=  userRepo.findByLastNameIgnoreCase(lastName);
		    }else {
		    	users =  userRepo.findAll();
		    }
		    if(users.isEmpty()) {
		    	throw new UserNotFound("No user found for given name ");
		    }	
		    return users;
	}
	
	
}
	

