package ro.project.practica.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ro.project.practica.entity.Carti;
import ro.project.practica.entity.Persoana;

import java.util.List;

public interface CartiRepository extends JpaRepository<Carti,Long> {


}
