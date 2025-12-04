package com.uvgroup.mvc.web.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.HandlerInterceptor;

import com.uvgroup.mvc.web.util.SessionData;

public class SessionCheckInterceptor implements HandlerInterceptor {

	@Autowired
	private SessionData sessionData;

	@Override
	public boolean preHandle(final HttpServletRequest request,
			final HttpServletResponse response, final Object handler)
			throws Exception {
		if (sessionData.getUser() == null) {
			response.sendRedirect("/login");
			return false;
		} else {
			return true;
		}
	}
}
