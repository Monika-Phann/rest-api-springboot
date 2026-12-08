package kh.edu.istad.restapi.init;

import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInit implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(new User(null, "admin", "qwer", "Administrator", null));
            userRepository.save(new User(null, "manager", "qwer", "Manager", null));
            userRepository.save(new User(null, "editor", "qwer", "Editor", null));
            userRepository.save(new User(null, "customer", "qwer", "Chan Dara", null));
        }
    }
}