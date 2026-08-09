package com.staj.library_management.service;
import com.staj.library_management.model.User;
import com.staj.library_management.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }
    @Override
    public User saveUser(User user){
        return userRepository.save(user);
    }
    @Override
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    @Override
    public User getUserById(Long id){
        return userRepository.findById(id).orElse(null);
    }
    @Override
    public User updateUser(Long id, User userDetails){
        User user = userRepository.findById(id).orElse(null);
        if (user != null){
            user.setUsername(userDetails.getUsername());
            user.setPassword(userDetails.getPassword());
            user.setEmail(userDetails.getEmail());
            return userRepository.save(user);
        }
        return null;
    }
    @Override
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }
}