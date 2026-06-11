package nl.saxion.sdp.exercises.week4.exe2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ObjectMapper objectMapper = new ObjectMapper();
    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        int input = 0;
        Book booke = mapper.readValue(new FileInputStream("resources/book.json"), Book.class);
        ObjectReader reader = objectMapper.readerForListOf(Book.class);
        ArrayList<Book> books = reader.readValue(new FileInputStream("resources/books.json"));
        while (input != -1) {
            prettyPrint(books);
            System.out.println("1. Add Book");
            System.out.println("0. Exit");
            input = scanner.nextInt();
            if (input == 1) {
                addBook(books);
            }
            if (input == 0) {
                break;
            }
        }


    }
    public static void prettyPrint(ArrayList<Book> books) {
        for (Book b: books){
            System.out.println(b);
            System.out.println("=============");
        }
    }
    public static void addBook(ArrayList<Book> books) {
        Scanner scanner1 = new Scanner(System.in);
        System.out.println("Enter title: ");
        String title = scanner1.nextLine();
        System.out.println("Enter author: ");
        String author = scanner1.nextLine();
        System.out.println("Enter year: ");
        int year = scanner1.nextInt();
        Book book = new Book(title, author, year);
        books.add(book);
        try {
            objectMapper.writeValue(new FileOutputStream("resources/books.json"), books);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}
