package com.uvgroup.mvc.web.common.tags;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

import com.uvgroup.mvc.web.common.util.TodoListUtils;

import java.io.IOException;



public class StatusStyleTag extends SimpleTagSupport {

	
	private boolean status;

	@Override
	public void doTag() throws JspException, IOException {

		JspWriter out = getJspContext().getOut();
		String statusStyle = TodoListUtils.getStatusStyle(status);
		out.print(statusStyle);

	}

	

	public void setStatus(boolean status) {
		this.status = status;
	}

}
