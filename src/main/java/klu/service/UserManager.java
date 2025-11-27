package klu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import klu.model.User;
import klu.repository.UserRepository;

@Service
public class UserManager {
	@Autowired
	UserRepository ur;
	public String addUser(User u) {
//		if(ur.validateEmail(u.getUsername()) > 0) {
//				return "401::email already exists";
//		}
		ur.save(u);
		return "200::Registartion done Successfull";
	}
	public List<User> getAllUsers(User u){
		return ur.findAll();
	}
	public String deleteUser(Long id) {
		ur.deleteById(id);
		return "200::Deleted Successfully";
	}

}
