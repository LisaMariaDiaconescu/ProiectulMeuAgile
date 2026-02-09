package ro.project.practica.service;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import ro.project.practica.config.AuthDataRequest;
import ro.project.practica.dto.UserDtoWithPassword;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public interface AuthService {


    ResponseEntity<?> loginAction(AuthDataRequest authRequest, HttpServletRequest request);

    ResponseEntity<?> logoutAction(HttpServletRequest request, HttpServletResponse response, UserDetails userDetails);
}
