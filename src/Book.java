public class Book {

    private String title;
    private String genre;
    private String author;
    private String publisher;
    private int yearOfPublishing;
    private String isbnNum;
    private int numPages;
    private String language;
    private boolean isAvailable;
    private String borrowedDate;
    private String returnDate;
    private int collectionPeriod;
    private int borrowedCount;

    public Book() {
        this.title = setTitle();
        this.author = setAuthors();
        this.publisher = setPublishing();
        this.yearOfPublishing = setYearOfPublication();
        this.isbnNum = setIsbnNum();
        this.numPages = setNumPages();
        this.isAvailable = setIsAvailable();
        this.borrowedCount = setBorrowedCount();
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", author='" + author + '\'' +
                ", publisher='" + publisher + '\'' +
                ", yearOfPublishing=" + yearOfPublishing +
                ", isbnNum='" + isbnNum + '\'' +
                ", language='" + language + '\'' +
                ", borrowedDate='" + borrowedDate + '\'' +
                ", returnDate='" + returnDate + '\'' +
                ", collectionPeriod=" + collectionPeriod +
                ", numPages=" + numPages +
                ", borrowedCount=" + borrowedCount +
                ", isAvailable=" + isAvailable +
                '}';
    }

    public String getTitle() {
        return title;
    }

    public String setTitle() {
        String title;
        while(true) {
            System.out.print("Заглавие: ");
            title = Main.scanner.nextLine();
            if (title.length() > 100) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }

    public String setAuthors() {
        String authors;
        while(true) {
            System.out.print("Автор: ");
            authors = Main.scanner.nextLine();
            if (authors.length() > 50) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.author = authors;
    }

    public String getPublisher() {
        return publisher;
    }

    public String setPublishing() {
        String publisher;
        while(true) {
            System.out.print("Издателство: ");
            publisher = Main.scanner.nextLine();
            if (publisher.length() > 50) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.publisher = publisher;
    }

    public int getYearOfPublishing() {
        return yearOfPublishing;
    }

    public int setYearOfPublication() {
        int yearOfPublication;
        while(true) {
            System.out.print("Година на издаване: ");
            yearOfPublication = Integer.parseInt(Main.scanner.nextLine()) ;
            if (yearOfPublication < 0 || yearOfPublication > 2025) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.yearOfPublishing = yearOfPublication;
    }

    public String getIsbnNum() {
        return isbnNum;
    }

    public String setIsbnNum() {
        String isbnNum;
        while(true) {
            System.out.print("ISBN номер: ");
            isbnNum = Main.scanner.nextLine();
            if (isbnNum.length() > 10 ) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.isbnNum = isbnNum;
    }

    public int getNumPages() {
        return numPages;
    }

    public int setNumPages() {
        int numPages;
        while(true) {
            System.out.print("Брой страници: ");
            numPages = Integer.parseInt(Main.scanner.nextLine());
            if (numPages < 0 ) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.numPages = numPages;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public boolean getAvailable() {
        return isAvailable;
    }

    public boolean setIsAvailable() {
        String isAvailable;
        while(true) {
            System.out.print("Налична ли е книгата (да/не): ");
            isAvailable = Main.scanner.nextLine().toLowerCase();
            if (!isAvailable.equals("не") && !isAvailable.equals("да")) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        if (isAvailable.equals("не")){
            return this.isAvailable = false;
        }
        return this.isAvailable =  true;
    }

    public String getBorrowedDate() {
        return borrowedDate;
    }

    public String setBorrowedDate() {
        String borrowedDate;
        while(true) {
            System.out.print("Въведи дата на заемане (ДД.ММ.ГГГГ): ");
            borrowedDate = Main.scanner.nextLine();
            if (borrowedDate.length() != 10 ) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.borrowedDate = borrowedDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public String setReturnDate() {
        String returnDate;
        while(true) {
            System.out.print("Въведи дата на връщане (ДД.ММ.ГГГГ): ");
            returnDate = Main.scanner.nextLine();
            if (returnDate.length() != 10 ) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.returnDate = returnDate;
    }

    public int getCollectionPeriod() {
        return collectionPeriod;
    }

    public int setCollectionPeriod() {
        int collectionPeriod;
        while(true) {
            System.out.print("Въведи период на заемане в месеци: ");
            collectionPeriod = Integer.parseInt(Main.scanner.nextLine());
            if (collectionPeriod < 0 ) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.collectionPeriod = collectionPeriod;
    }

    public int getBorrowedCount() {
        return borrowedCount;
    }

    public int setBorrowedCount() {
        int borrowedCount;
        while(true) {
            System.out.print("Брой взимания: ");
            borrowedCount = Integer.parseInt(Main.scanner.nextLine());
            if (borrowedCount < 0 ) {
                System.out.println("Невалидни данни. Опитайте отново!");
                continue;
            }
            break;
        }
        return this.borrowedCount =  borrowedCount;
    }
}
