package com.staj.library_management.repository;
import com.staj.library_management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User, Long>{
}