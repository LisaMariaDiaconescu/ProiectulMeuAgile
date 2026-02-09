package ro.project.practica.service;

import ro.project.practica.dto.PersoanaDto;
import ro.project.practica.dto.UserDtoWithPassword;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

public interface RegisterService {

    void registerAction (UserDtoWithPassword userDto, HttpServletRequest request, String lang);
}
