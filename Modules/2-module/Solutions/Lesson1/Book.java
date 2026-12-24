package Lesson1;

public class Book {
    String name;
    String author;
    int numberOfPages;

    public void printName() {
        System.out.println("Name: " + name);
    }

    public void printAuthor() {
        System.out.println("Author: " + author);
    }

    public void printNumberOfPages() {
        System.out.println("Number of pages: " + numberOfPages);
    }

    public static void main(String[] args) {
        Book modernJavaInAction = new Book();
        modernJavaInAction.name = "Modern Java in Action";
        modernJavaInAction.author = "Mario Fusco";
        modernJavaInAction.numberOfPages = 560;
        modernJavaInAction.printName();
        modernJavaInAction.printAuthor();
        modernJavaInAction.printNumberOfPages();
    }
}

