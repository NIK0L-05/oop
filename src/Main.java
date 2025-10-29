import java.util.Scanner;

public class Main {

    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Library library = new Library();

        System.out.println("Здравейте, моля въведете информация за библиотека!");
        library.setName();
        library.setAddress();
        library.setNumEmployees();

        System.out.println("""
                
                Меню
                1. Добавяне на книга
                2. Премахване на книга
                3. Търсене на книга
                4. Обновяване на книга
                5. Пълен списък с книги
                6. Изход
                """);

        while (true){
            System.out.print("\nВъведи число от менюто: ");
            switch (Integer.parseInt(scanner.nextLine())){
                case 1 -> library.books.add(new Book());
                case 2 -> library.remove();
                case 3 -> library.search();
                case 4 -> library.change();
                case 5 -> library.list();
                case 6 -> {
                    System.out.println("Довиждане! До нови срещи!");
                    return;
                }
                default -> System.out.println("Невалидни данни! Въведи отново!");
            }

        }
    }

}
