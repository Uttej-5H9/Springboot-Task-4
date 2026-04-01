package springboot.Task_3.service;


import org.springframework.stereotype.Service;
import springboot.Task_3.dto.UserDTO;
import springboot.Task_3.entity.User;
import springboot.Task_3.exception.ResourceNotFoundException;
import springboot.Task_3.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository UserRepository;
    public UserService(UserRepository userRepository) {
        this.UserRepository = userRepository;
    }


    public User saveUser(UserDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        return UserRepository.save(user);  // instance method
    }

    public User getUserById(Long id) {
        return UserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}