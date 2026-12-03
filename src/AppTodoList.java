public class AppTodoList {

    public static String[] model = new String[10];

    public static java.util.Scanner scanner = new java.util.Scanner(System.in);

    public static void main(String[] args) {

        viewShowTodoList();

    }

    public static void showTodoList() {
        System.out.println("TODOLIST :");
        for (var i = 0; i < model.length; i++ ) {
            var todo = model[i];
            var no = i + 1;

            if (todo != null) {
                System.out.println(no + ". " + todo);
            }
        }
    }

    public static void testShowTodoList() {
        model[0] = "Belajar java dasar";
        model[1] = "Membuat aplikasi todolist";
        showTodoList();
    }


    public static void addTodoList(String todo) {
        var isFull = true;
        // Cek model isFull
        for (int i = 0; i < model.length; i++ ) {
            if (model[i] == null) {
                //model masih ada yang kosong
                isFull = false;
                break;
            }
        }
        
        // Resize
        if (isFull) {
            var temp = model;
            model = new String[model.length * 2];

            for (int i = 0; i < temp.length; i++) {
                model[i] = temp[i];
            }
        }

        for (var i = 0; i < model.length; i++ ) {
            if (model[i] == null) {
                model[i] = todo;
                break;
            }
        }
    }

    public static void testAddTodoList() {
        for (int i = 0; i < 25; i++) {
            addTodoList("Contoh Todo ke " + i);
        }

        showTodoList();
    }


    public static boolean deleteTodoList(Integer number) {
        if ((number - 1) >= model.length) {
            return false;
        }

        if (model[number - 1] == null) {
            return false;
        } else {
            for (int i = (number - 1); i < model.length; i++) {
                if (i == model.length - 1) {
                    model[i] = null;
                } else {
                    model[i] = model[i + 1];
                }
            }
            
            return true;
        }
    }

    public static void testDeleteTodoList() {
        addTodoList("Satu");
        addTodoList("Dua");
        addTodoList("Tiga");
        addTodoList("Empat");
        addTodoList("Lima");

        var result = deleteTodoList(20);
        System.out.println(result);

        result = deleteTodoList(7);
        System.out.println(result);

        result = deleteTodoList(2);
        System.out.println(result);

        showTodoList();
    }

    public static String input(String info) {
        System.out.print(info + " : ");
        return scanner.nextLine();
    }

    public static void testInput() {
        var name = input("Nama");
        System.out.println("Hi " + name);

        var channel = input("Channel");
        System.out.println(channel);
    }

    public static void viewShowTodoList() {
        label:
        while (true) {
            showTodoList();

            System.out.println("Menu");
            System.out.println("1. Tambah");
            System.out.println("2. Hapus");
            System.out.println("x. Keluar");

            var input = input("Pilih");
            switch (input) {
                case "1":
                    viewAddTodoList();
                    break;
                case "2":
                    viewDeleteTodoList();
                    break;
                case "x":
                    break label;
                default:
                    System.out.println("Pilihan tidak ditemukan");
                    break;
            }
        }
    }

    public static void testViewShowTodoList() {
        addTodoList("Satu");
        addTodoList("Dua");
        addTodoList("Tiga");
        addTodoList("Empat");
        addTodoList("Lima");

        viewShowTodoList();
    }

    public static void viewAddTodoList() {
        System.out.println("MENAMBAH TODOLIST");
        var todo = input("Todo (x Jika Batal)");
        if (todo.equals("x")) {
            // Batal
        } else {
            addTodoList(todo);
        }
    }

    public static void testViewAddTodoList() {
        addTodoList("Satu");
        addTodoList("Dua");
        viewAddTodoList();

        showTodoList();
    }

    public static void viewDeleteTodoList() {
        System.out.println("MENGHAPUS TODOLIST");
        var number = input("Nomor Yang Dihapus (x Jika Batal)");
        if (number.equals("x")) {
            // Batal
        } else {
            boolean success = deleteTodoList(Integer.valueOf(number));
            if (!success) {
                System.out.println("Gagal menghapus todolist : " + number);
            }
        }
    }

    public static void testViewDeleteTodoList() {
        addTodoList("Satu");
        addTodoList("Dua");
        addTodoList("Tiga");

        showTodoList();
        viewDeleteTodoList();
        showTodoList();
    }
}
