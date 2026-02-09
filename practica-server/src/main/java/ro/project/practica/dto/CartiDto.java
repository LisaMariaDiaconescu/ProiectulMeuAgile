package ro.project.practica.dto;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;
import ro.project.practica.entity.User;

import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

public class CartiDto {

    private Long id;
    @Column(name="titlu_carte")
    private String titluCarte;
    private String descriere;

    private Long idAutor;

    private Integer gencarte;

    private String pdfPath;

    private String imgPath;
    private Integer varsta;
    private Integer nivelDificultate;
    private Integer stareSpirit;
    private Integer twist;
    private UserDto user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitluCarte() {
        return titluCarte;
    }

    public void setTitluCarte(String titluCarte) {
        this.titluCarte = titluCarte;
    }

    public String getDescriere() {
        return descriere;
    }

    public void setDescriere(String descriere) {
        this.descriere = descriere;
    }

    public Long getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(Long idAutor) {
        this.idAutor = idAutor;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public Integer getGencarte() { return gencarte; }

    public void setGencarte(Integer gencarte) { this.gencarte = gencarte; }

    public String getPdfPath() {
        return pdfPath;
    }

    public void setPdfPath(String pdfPath) {
        this.pdfPath = pdfPath;
    }

    public String getImgPath() {
        return imgPath;
    }

    public void setImgPath(String imgPath) {
        this.imgPath = imgPath;
    }

    public Integer getVarsta() {
        return varsta;
    }

    public void setVarsta(Integer varsta) {
        this.varsta = varsta;
    }

    public Integer getNivelDificultate() {
        return nivelDificultate;
    }

    public void setNivelDificultate(Integer nivelDificultate) {
        this.nivelDificultate = nivelDificultate;
    }

    public Integer getStareSpirit() {
        return stareSpirit;
    }

    public void setStareSpirit(Integer stareSpirit) {
        this.stareSpirit = stareSpirit;
    }

    public Integer getTwist() {
        return twist;
    }

    public void setTwist(Integer twist) {
        this.twist = twist;
    }
}
