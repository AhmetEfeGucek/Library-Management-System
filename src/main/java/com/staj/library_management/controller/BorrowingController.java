package com.staj.library_management.controller;
import com.staj.library_management.model.Borrowing;
import com.staj.library_management.service.BorrowingService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/borrowings")
public class BorrowingController{
    private final BorrowingService borrowingService;
    public BorrowingController(BorrowingService borrowingService){
        this.borrowingService = borrowingService;
    }
    @PostMapping
    public Borrowing createBorrowing(@RequestBody Borrowing borrowing){
        return borrowingService.saveBorrowing(borrowing);
    }
    @GetMapping
    public List<Borrowing> getAllBorrowings(){
        return borrowingService.getAllBorrowings();
    }
    @GetMapping("/{id}")
    public Borrowing getBorrowingById(@PathVariable Long id){
        return borrowingService.getBorrowingById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteBorrowing(@PathVariable Long id){
        borrowingService.deleteBorrowing(id);
    }
}