package com.uvgroup.mvc.web.util;

import java.io.Serializable;
import java.util.Locale;

import com.uvgroup.mvc.core.domain.User;


public class SessionData implements Serializable {

	private static final long serialVersionUID = 2965470742449936596L;

	public SessionData() {
		super();
	}

	private User user;

	private Locale locale;

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Locale getLocale() {
		return locale;
	}

	public void setLocale(Locale locale) {
		this.locale = locale;
	}
}
