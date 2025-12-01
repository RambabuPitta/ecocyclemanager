package com.rd.ecm.usermanagement.service;

import com.rd.ecm.usermanagement.model.User;

public interface UserService {

    User registerUser(User user);

    User getUserByPhone(String phoneNumber);

	Object getUserByPhoneNumber(String email);

	User registerByPhone(String phoneNumber);
}
	