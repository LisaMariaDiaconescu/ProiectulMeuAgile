package ro.project.practica.dto;
public class PersoanaDto {

    private Long id;
    private String nume;
    private String prenume;
    private Integer varsta;
    private String mail;
    
    public Long getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public Integer getVarsta() {
        return varsta;
    }

    public String getMail() {
        return mail;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public void setVarsta(Integer varsta) {
        this.varsta = varsta;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }
}
