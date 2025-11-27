package klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import klu.model.User;
import klu.service.UserManager;

@RestController
@RequestMapping("/banking")
@CrossOrigin("*")
public class UserController {
	@Autowired
	UserManager um;
	@PostMapping("/signup")
	public String addUser(@RequestBody User u) {
		return um.addUser(u);
	}
	@GetMapping("/allUsers")
	public List<User> getAllUsers(User u){
		return um.getAllUsers(u);
	}
	@DeleteMapping("/delete/{id}")
	public String deleteUser(@PathVariable Long id) {
		return um.deleteUser(id);
		
	}
	
}
