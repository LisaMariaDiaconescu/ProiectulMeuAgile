package ro.project.practica.service.impl;

import org.springframework.stereotype.Service;
import ro.project.practica.dto.UserDtoWithPassword;
import ro.project.practica.dto.mapper.CustomModelMapper;
import ro.project.practica.entity.User;
import ro.project.practica.config.CustomPasswordEncoder;
import ro.project.practica.exceptie.ValidationException;
import ro.project.practica.repository.UserRepository;
import ro.project.practica.service.RegisterService;

import javax.servlet.http.HttpServletRequest;

@Service
public class RegisterServiceImpl implements RegisterService {


    private final CustomModelMapper customModelMapper;

    private final CustomPasswordEncoder customPasswordEncoder;
    private final UserRepository userRepository;
    public RegisterServiceImpl(final CustomModelMapper customModelMapper,
                               final CustomPasswordEncoder customPasswordEncoder,
                               final UserRepository userRepository) {
        this.customModelMapper=customModelMapper;
        this.customPasswordEncoder = customPasswordEncoder;
        this.userRepository = userRepository;
    }


    @Override
    public void registerAction(UserDtoWithPassword userDto, HttpServletRequest request, String lang) {
        if (userDto.getId() != null) {
            throw new ValidationException("Nu poate avea ID", userDto);
        }
        String password=userDto.getParola();
        String encodedPassword = customPasswordEncoder.encode(password);
        userDto.setParola(encodedPassword);
        User userToSave = customModelMapper.map(userDto, User.class);
        userRepository.save(userToSave);

    }

}
