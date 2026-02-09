package ro.project.practica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.project.practica.entity.Persoana;

public interface PersoanaRepository extends JpaRepository<Persoana,Long> {

}
