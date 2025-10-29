import java.util.ArrayList;

public class Library {

    private String name;
    private String address;
    private int numEmployees;
    public ArrayList<Book> books = new ArrayList<>();

    public void list(){
        for (Book book : books){
            System.out.println(book);
        }
    }
    public void remove(){
        System.out.println("""
                    Избери по кой критерий да триеш книги:
                    1. Име
                    2. ISBN
                    """);
        int choice = Integer.parseInt(Main.scanner.nextLine());

        System.out.print("Въведи стойността: ");
        String value = Main.scanner.nextLine();

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            if ((choice == 1 && book.getTitle().equalsIgnoreCase(value)) ||
                    (choice == 2 && book.getIsbnNum().equalsIgnoreCase(value))) {
                books.remove(i);
                System.out.println("Книгата е изтрита!");
                return;
            }
        }

        System.out.println("Книгата не е намерена!");
    }
    public void search(){
        System.out.println("""
                            Моля изберете по кой критерий ще търсите книгата:
                            1. Име
                            2. Автор
                            3. Година на издаване
                            4. ISBN
                            """);

        System.out.print("\nВъведи число от менюто: ");
        switch (Integer.parseInt(Main.scanner.nextLine())) {
            case 1 -> searchByName();
            case 2 -> searchByAuthor();
            case 3 -> searchByYear();
            case 4 -> searchByISBN();
            default -> System.out.println("Невалидни данни!");
        }
    }
    public void searchByName(){
        System.out.print("Въведи името на книгата която търсиш: ");
        String searchedBook = Main.scanner.nextLine();
        boolean isFound = false;
        for (Book book : books) {
            if (book.getTitle().equals(searchedBook)){
                System.out.println(book);
                isFound = true;
            }
            if (!isFound){
                System.out.println("Книгата не е намерена!");
            }
        }
    }
    public void searchByAuthor(){
        System.out.print("Въведи името на автора на книгата която търсиш: ");
        String searchedBook = Main.scanner.nextLine();
        boolean isFound = false;
        for (Book book : books) {
            if (book.getAuthor().equals(searchedBook)){
                System.out.println(book);
                isFound = true;
            }
            if (!isFound){
                System.out.println("Книгата не е намерена!");
            }
        }
    }
    public void searchByYear(){
        System.out.print("Въведи годината на публикуване на книгата която търсиш: ");
        int searchedBook = Integer.parseInt(Main.scanner.nextLine());
        boolean isFound = false;
        for (Book book : books) {
            if (book.getYearOfPublishing() == searchedBook){
                System.out.println(book);
                isFound = true;
            }
            if (!isFound){
                System.out.println("Книгата не е намерена!");
            }
        }
    }
    public void searchByISBN(){
        System.out.print("Въведи ISBN на книгата която търсиш: ");
        String searchedBook = Main.scanner.nextLine();
        boolean isFound = false;
        for (Book book : books) {
            if (book.getIsbnNum().equals(searchedBook)){
                System.out.println(book);
                isFound = true;
            }
            if (!isFound){
                System.out.println("Книгата не е намерена!");
            }
        }
    }
    public void change(){
        System.out.print("Въведи ISBN на книгата която търсиш: ");
        String searchedBook = Main.scanner.nextLine();
        boolean isFound = false;
        for (Book book : books) {
            if (book.getIsbnNum().equals(searchedBook)){
                found(book);
                System.out.println("Успешно променена!");
                isFound = true;
            }
            if (!isFound){
                System.out.println("Книгата не е намерена!");
            }
        }
    }
    public static void found(Book book){
    System.out.println("""
                            Моля изберете какво искате да обновите:
                            1. наличност
                            2. дата, на която е взета книгата
                            3. дата, на която трябва да се върне книгата
                            4. период на вземане
                            5. колко пъти книгата е взимана от библиотеката
                            """);

    System.out.print("\nВъведи число от менюто: ");
    switch (Integer.parseInt(Main.scanner.nextLine())) {
        case 1 -> book.setIsAvailable();
        case 2 -> book.setBorrowedDate();
        case 3 -> book.setReturnDate();
        case 4 -> book.setCollectionPeriod();
        case 5 -> book.setBorrowedCount();
        default -> System.out.println("Невалидни данни!");
    }
    }

    public void setName() {
        String name;
        while(true){
            System.out.print("Въведи име на библиотеката: ");
            name = Main.scanner.nextLine();
            if (name.length() > 100){
                System.out.println("Наименованието на библиотеката надвишава 100 символа! Опитайте отново!");
                continue;
            }
            break;
        }
    }

    public void setAddress() {
        String address;
        while(true){
            System.out.print("Въведи адрес на библиотеката: ");
            address = Main.scanner.nextLine();
            if (address.length() > 500){
                System.out.println("Адреса на библиотеката надвишава 500 символа! Опитайте отново!");
                continue;
            }
            break;
        }
    }

    public void setNumEmployees() {
        int numEmployees;
        while(true){
            System.out.print("Въведи брой служители в библиотеката: ");
            numEmployees = Integer.parseInt(Main.scanner.nextLine());
            if (numEmployees < 0 || numEmployees >= 50){
                System.out.println("Невалиден брой служители. Опитайте отново!");
                continue;
            }
            break;
        }
    }
}
