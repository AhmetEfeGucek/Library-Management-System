package com.staj.library_management.controller;
import com.staj.library_management.model.Book;
import com.staj.library_management.service.BookService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/books")
public class BookController{
    private final BookService bookService;
    public BookController(BookService bookService){
        this.bookService = bookService;
    }
    @PostMapping
    public Book createBook(@RequestBody Book book){
        return bookService.saveBook(book);
    }
    @GetMapping
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
    }
}