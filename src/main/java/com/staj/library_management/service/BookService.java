package com.staj.library_management.service;
import com.staj.library_management.model.Book;
import java.util.List;
public interface BookService{
    Book saveBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(Long id);
    void deleteBook(Long id);
}