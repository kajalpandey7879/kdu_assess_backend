package com.example.BookApplication.Service;

import com.example.BookApplication.Entity.Book;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    // ✅ In-memory list
    private final List<Book> books = new ArrayList<>();

    // Add book
    public Book addBook(Book book) {
        books.add(book);
        return book;
    }

    // Search books by author
    public List<Book> getBooksByAuthor(String authorName) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(authorName))
                .collect(Collectors.toList());
    }
}
