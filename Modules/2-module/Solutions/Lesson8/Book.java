package Lesson8;

public record Book(String name, String author, int pageCount, double bookPrice) {
    public Book{
        if (name == null || name.isBlank()) { System.out.println("value can not be null or blank for book's name"); }
        if (author == null || author.isBlank()) { System.out.println("value can not be null or blank for book's author"); }
        if ( pageCount < 0) { System.out.println("Page Count can not be less than zero"); }
    }

    public static void main(String[] args) {
        // valid book
        Book book1 = new Book("Clean Code", "Robert Martin", 464, 35.99);
        System.out.println(book1);

        // invalid name and author
        Book book2 = new Book("", "", 200, 25.50);
        System.out.println(book2);

        // Null values and negative page count
        Book book3 = new Book(null, null, -50, 15.99);
        System.out.println(book3);
    }
}
