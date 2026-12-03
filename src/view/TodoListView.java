package view;

import service.TodoListService;
import util.InputUtil;

public class TodoListView {

    private TodoListService todoListService;

    public TodoListView(TodoListService todoListService) {
        this.todoListService = todoListService;
    }

    public void showTodoList() {
        label:
        while (true) {
            todoListService.showTodoList();

            System.out.println("Menu");
            System.out.println("1. Tambah");
            System.out.println("2. Hapus");
            System.out.println("x. Keluar");

            var input = InputUtil.input("Pilih");
            switch (input) {
                case "1":
                    addTodoList();
                    break;
                case "2":
                    deleteTodoList();
                    break;
                case "x":
                    break label;
                default:
                    System.out.println("Pilihan tidak ditemukan");
                    break;
            }
        }
    }

    public void addTodoList() {
        System.out.println("MENAMBAH TODOLIST");
        var todo = InputUtil.input("Todo (x Jika Batal)");
        if (todo.equals("x")) {
            // Batal
        } else {
            todoListService.addTodoList(todo);
        }
    }

    public void deleteTodoList() {
        System.out.println("MENGHAPUS TODOLIST");
        var number = InputUtil.input("Nomor Yang Dihapus (x Jika Batal)");
        if (number.equals("x")) {
            // Batal
        } else {
            todoListService.deleteTodoList(Integer.valueOf(number));
        }
    }

}
