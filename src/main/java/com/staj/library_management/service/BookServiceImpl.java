package com.staj.library_management.service;
import com.staj.library_management.model.Book;
import com.staj.library_management.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class BookServiceImpl implements BookService{
    private final BookRepository bookRepository;
    public BookServiceImpl(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }
    @Override
    public Book saveBook(Book book){
        return bookRepository.save(book);
    }
    @Override
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }
    @Override
    public Book getBookById(Long id){
        return bookRepository.findById(id).orElse(null);
    }
    @Override
    public void deleteBook(Long id){
        bookRepository.deleteById(id);
    }
}