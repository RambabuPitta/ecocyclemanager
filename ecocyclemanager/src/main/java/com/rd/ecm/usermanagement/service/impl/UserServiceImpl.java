package com.rd.ecm.usermanagement.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rd.ecm.usermanagement.model.User;
import com.rd.ecm.usermanagement.repository.UserRepository;
import com.rd.ecm.usermanagement.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(User user) {

        // Check if phone already exists
        if (userRepository.existsByPhoneNumber(user.getPhoneNumber())) {
            throw new RuntimeException("Phone number already registered!");
        }

        return userRepository.save(user);
    }

    @Override
    public User getUserByPhone(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

	@Override
	public Object getUserByPhoneNumber(String email) {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	 @Override
	    public User registerByPhone(String phoneNumber) {
	        // avoid duplicate
	        Optional<User> existing = userRepository.findByPhoneNumber(phoneNumber);
	        if (existing.isPresent()) {
	            return existing.get();
	        }
	        User u = new User();
	        u.setPhoneNumber(phoneNumber);
	        u.setFullName(null);     // no name initially
	        u.setRole("USER");       // default role
	        return userRepository.save(u);
	    }
}
