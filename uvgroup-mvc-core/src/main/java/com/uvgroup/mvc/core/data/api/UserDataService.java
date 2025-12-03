package com.uvgroup.mvc.core.data.api;

import com.uvgroup.mvc.core.domain.User;


public interface UserDataService {

	
	User getUserByEmail(final String email);

	
	boolean login(final String email, final String password);

	
	User create(final User user);

	
	User update(User user);

	
	void remove(final User user);

}
