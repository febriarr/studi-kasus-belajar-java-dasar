package service;

import entity.TodoList;
import repository.TodoListRepository;

public class TodoListServiceImpl implements TodoListService{

    private TodoListRepository todoListRepository;

    public TodoListServiceImpl(TodoListRepository todoListRepository) {
        this.todoListRepository = todoListRepository;
    }

    @Override
    public void showTodoList() {
        TodoList[] model = todoListRepository.getAll();

        System.out.println("TODOLIST :");
        for (var i = 0; i < model.length; i++ ) {
            var todolist = model[i];
            var no = i + 1;

            if (todolist != null) {
                System.out.println(no + ". " + todolist.getTodo());
            }
        }
    }

    @Override
    public void addTodoList(String todo) {
        TodoList todoList = new TodoList(todo);
        todoListRepository.add(todoList);
        System.out.println("SUKSES MENAMBAH TODOLIST : " + todo);
    }

    @Override
    public void deleteTodoList(Integer number) {
        boolean success = todoListRepository.delete(number);
        if (success) {
            System.out.println("SUKSES MENGHAPUS TODOLIST : " + number);
        } else {
            System.out.println("GAGAL MENGHAPUS TODOLIST : " + number);
        }
    }
}
