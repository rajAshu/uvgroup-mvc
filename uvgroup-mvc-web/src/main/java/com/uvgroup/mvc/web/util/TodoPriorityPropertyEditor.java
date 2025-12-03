package com.uvgroup.mvc.web.util;

import java.beans.PropertyEditorSupport;

import com.uvgroup.mvc.core.domain.Priority;

public class TodoPriorityPropertyEditor extends PropertyEditorSupport {

	@Override
	public String getAsText() {
		Priority value = (Priority) getValue();
		return value.toString();
	}

	@Override
	public void setAsText(String text) throws IllegalArgumentException {
		setValue(Priority.valueOf(text));
	}
}
