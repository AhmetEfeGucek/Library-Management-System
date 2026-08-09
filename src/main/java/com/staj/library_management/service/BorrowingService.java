package com.staj.library_management.service;
import com.staj.library_management.model.Borrowing;
import java.util.List;
public interface BorrowingService{
    Borrowing saveBorrowing(Borrowing borrowing);
    List<Borrowing> getAllBorrowings();
    Borrowing getBorrowingById(Long id);
    void deleteBorrowing(Long id);
}