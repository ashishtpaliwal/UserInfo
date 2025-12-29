package User.UserInfo.Controller;

import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import User.UserInfo.Entity.User;
import User.UserInfo.Service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/user")
public class UserController {

	private final UserService Service;

	public UserController(UserService Service) { 
		this.Service = Service; 
		}
	 

	@GetMapping
	public List<User> getAllUsers() {
		return Service.getAllUser();
	}
	
	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user) {

		User savedUser = Service.createUser(user);
		return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity<User> getuserbyid(@PathVariable Long id) {
		return ResponseEntity.ok(Service.getUserById(id));
	}

	@GetMapping("/search/name")
	public ResponseEntity<List<User>> searchByname(@RequestParam(required = false) String firstName, @RequestParam(required = false) String LastName) {
		return ResponseEntity.ok(Service.searchbyname(firstName, LastName));
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
		return ResponseEntity.ok(Service.updateUser(id, user));
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<User>deleteuser(@PathVariable Long id){
		Service.deleteUser(id);
		return ResponseEntity.noContent().build();
		
	}

}
