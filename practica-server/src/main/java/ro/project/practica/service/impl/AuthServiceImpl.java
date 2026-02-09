package ro.project.practica.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Service;
import ro.project.practica.config.AuthDataRequest;
import ro.project.practica.repository.UserRepository;
import ro.project.practica.wrapper.ErrorResponse;
import ro.project.practica.entity.User;
import ro.project.practica.service.AuthService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;

    public AuthServiceImpl(final AuthenticationManager authenticationManager,
                           final UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
    }

    @Override
    public ResponseEntity<?> loginAction(AuthDataRequest authRequest, HttpServletRequest request) {
        try {
            Authentication authenticationToken = new UsernamePasswordAuthenticationToken(authRequest.getUsername(),
                    authRequest.getPassword());
            final Authentication authentication = authenticationManager.authenticate(authenticationToken);
            SecurityContextHolder.getContext().setAuthentication(authentication);

            UserDetails principal =(UserDetails) authentication.getPrincipal();
            User userToReturn = this.userRepository.findFirstByUtilizator(principal.getUsername());
            userToReturn.setParola(null);

            HttpSession session = request.getSession(true);
            session.setAttribute("SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());

            return ResponseEntity.ok(userToReturn);
        } catch (Exception exc) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ErrorResponse(exc.getMessage()));
        }
    }

    @Override
    public ResponseEntity<?> logoutAction(HttpServletRequest request, HttpServletResponse response, UserDetails userDetails) {
        if (userDetails != null) {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null) {
                new SecurityContextLogoutHandler().logout(request, response, authentication);
            }
        }
    return ResponseEntity.ok().build();
    }
}
