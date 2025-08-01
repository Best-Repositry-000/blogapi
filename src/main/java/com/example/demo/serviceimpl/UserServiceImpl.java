package com.example.demo.serviceimpl;
import com.example.demo.dto.LoginDTO;
import com.example.demo.exception.UserExceptionHandler;
import com.example.demo.model.UserAccount;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserRepository userRepository;

    @Override
    public String registerUser(UserAccount user) {
        UserAccount newUser = new UserAccount();
        newUser.setEmail(user.getEmail());
        newUser.setUsername(user.getUsername());
        newUser.setPassword(user.getPassword());
        userRepository.save(user);
        return "User has been registered successfully";
    }
    @Override
    public String loginUser(LoginDTO login){
        String response;
        UserAccount existing = userRepository.findByEmailIgnoreCase(String.valueOf(login.getEmail()))
                .orElseThrow(() -> new UserExceptionHandler("User Details not found"));
        if (!existing.getPassword().equals(login.getPassword())) {
            response = "Invalid Email or Password";
        }
        else {
            response = "Successfully logged in";
        }
        return response;
    }
}