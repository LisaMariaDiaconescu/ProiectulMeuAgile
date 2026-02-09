package ro.project.practica.controller;

import org.springframework.web.bind.annotation.*;
import ro.project.practica.dto.PersoanaDto;
import ro.project.practica.dto.UserDtoWithPassword;
import ro.project.practica.service.PersoanaService;
import ro.project.practica.service.RegisterService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/public")
public class PublicController {
    private final RegisterService registerService;
    public PublicController(RegisterService registerService) {
        this.registerService = registerService;
    }
    //@CrossOrigin(origins="http://localhost:4200")
    @PostMapping("/register")
    public void registerAction(@RequestBody UserDtoWithPassword user, @RequestParam String lang, HttpServletRequest request){
         registerService.registerAction(user, request, lang);
    }
}
