package com.staj.library_management.repository;
import com.staj.library_management.model.Borrowing;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BorrowingRepository extends JpaRepository<Borrowing, Long>{
}
