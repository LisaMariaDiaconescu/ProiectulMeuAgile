package ro.project.practica.service.impl;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ro.project.practica.repository.UserRepository;

import java.util.ArrayList;


@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailsServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        ro.project.practica.entity.User user = userRepository.findFirstByUtilizator(username);
        if (user == null) {
            throw new UsernameNotFoundException("credentiale invalide");
        }
        return new User(username, user.getParola(), new ArrayList<>());
    }
}
