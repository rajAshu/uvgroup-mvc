package com.uvgroup.mvc.core.data.api;

import com.uvgroup.mvc.core.domain.TodoItem;
import com.uvgroup.mvc.core.domain.TodoItemList;

public interface TodoDataService {

	TodoItem getTodoById(final long id);

	TodoItemList getTodoListByUser(final long userId);

	TodoItemList getTodoListByUserAndTitle(final long userId, final String title);

	TodoItem create(final TodoItem todoItem);

	TodoItem update(TodoItem todoItem);

	void remove(final TodoItem todoItem);

}
