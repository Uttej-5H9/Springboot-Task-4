package springboot.Task_3.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springboot.Task_3.entity.User;
import springboot.Task_3.repository.UserRepository;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User saveUserWithOrders(User user) {
        user.getOrders().forEach(order -> order.setUser(user));
        return userRepository.save(user);
    }

    public Optional<User> getUserWithOrders(Long id) {
        return userRepository.findById(id);
    }
}
