package ro.project.practica.dto;
public class UserDtoWithPassword extends UserDto{

    private String parola;


    public String getParola() {
        return parola;
    }

    public void setParola(String parola) {
        this.parola = parola;
    }
}
