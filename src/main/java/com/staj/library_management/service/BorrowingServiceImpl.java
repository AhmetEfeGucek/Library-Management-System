package com.staj.library_management.service;
import com.staj.library_management.model.Borrowing;
import com.staj.library_management.repository.BorrowingRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class BorrowingServiceImpl implements BorrowingService{
    private final BorrowingRepository borrowingRepository;
    public BorrowingServiceImpl(BorrowingRepository borrowingRepository){
        this.borrowingRepository = borrowingRepository;
    }
    @Override
    public Borrowing saveBorrowing(Borrowing borrowing){
        return borrowingRepository.save(borrowing);
    }
    @Override
    public List<Borrowing> getAllBorrowings(){
        return borrowingRepository.findAll();
    }
    @Override
    public Borrowing getBorrowingById(Long id){
        return borrowingRepository.findById(id).orElse(null);
    }
    @Override
    public void deleteBorrowing(Long id){
        borrowingRepository.deleteById(id);
    }
}