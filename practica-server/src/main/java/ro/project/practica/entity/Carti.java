package ro.project.practica.entity;

import org.hibernate.annotations.NotFound;
import org.hibernate.annotations.NotFoundAction;

import javax.persistence.*;

@Entity
@Table(name="carti")
public class Carti {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", nullable=false, unique=true)
    private Long id;

    @Column(name="titlu_carte")
    private String titluCarte;

    @Column(name="descriere")
    private String descriere;

    @Column(name="id_autor")
    private Long idAutor;

    @Column(name="gencarte")
    private String gencarte;

    @Column(name="pdf_path")
    private String pdfPath;

    @Column(name="img_path")
    private String imgPath;

    @Column(name="varsta")
    private String varsta;

    @Column(name="nivel_dificul")
    private String nivelDificultate;

    @Column(name="stare_spirit")
    private String stareSpirit;
    @Column(name="twist")
    private String twist;


    @ManyToOne
    @NotFound(action = NotFoundAction.IGNORE)
    @JoinColumn(name = "id_autor", insertable = false, updatable = false)
    private User user;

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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getGencarte() { return gencarte; }

    public void setGencarte(String gencarte) { this.gencarte = gencarte; }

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

    public String getVarsta() {
        return varsta;
    }

    public void setVarsta(String varsta) {
        this.varsta = varsta;
    }

    public String getNivelDificultate() {
        return nivelDificultate;
    }

    public void setNivelDificultate(String nivelDificultate) {
        this.nivelDificultate = nivelDificultate;
    }

    public String getStareSpirit() {
        return stareSpirit;
    }

    public void setStareSpirit(String stareSpirit) {
        this.stareSpirit = stareSpirit;
    }

    public String getTwist() {
        return twist;
    }

    public void setTwist(String twist) {
        this.twist = twist;
    }
}
