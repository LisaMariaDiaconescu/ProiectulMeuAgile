package ro.project.practica.entity;

import org.hibernate.annotations.Where;

import javax.persistence.*;

@Entity
@Table(name="users")
@Where(clause="valid='Y'")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", nullable=false, unique=true)
    private Long id;

    @Column(name="nume")
    private String nume;

    @Column(name="prenume")
    private String prenume;

    @Column(name="utilizator")
    private String utilizator;

    @Column(name="mail")
    private String mail;

    @Column(name="parola")
    private String parola;

    @Column(name="optiune")
    private String optiune;

    @Column(name="valid")
    private String valid="Y";

    public String getValid() {
        return valid;
    }

    public void setValid(String valid) {
        this.valid = valid;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public String getUtilizator() {
        return utilizator;
    }

    public void setUtilizator(String utilizator) {
        this.utilizator = utilizator;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getParola() {
        return parola;
    }

    public void setParola(String parola) {
        this.parola = parola;
    }

    public String getOptiune() {
        return optiune;
    }

    public void setOptiune(String optiune) {
        this.optiune = optiune;
    }
}
