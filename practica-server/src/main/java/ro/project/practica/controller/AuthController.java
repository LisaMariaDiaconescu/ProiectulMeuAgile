package ro.project.practica.controller;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import ro.project.practica.config.AuthDataRequest;
import ro.project.practica.service.AuthService;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@RestController
@RequestMapping(path = "/api/v1/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

   // @CrossOrigin(origins="http://localhost:4200")
    @PostMapping("/login")
    public ResponseEntity<?> loginAction(@RequestBody AuthDataRequest authRequest, HttpServletRequest request){
       return authService.loginAction(authRequest, request);
    }

    @GetMapping("/logout")
    public ResponseEntity<?> logoutAction(HttpServletRequest request, HttpServletResponse response, @AuthenticationPrincipal UserDetails userDetails){
        return authService.logoutAction(request, response, userDetails);
    }
}
