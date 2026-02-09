package ro.project.practica.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import ro.project.practica.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
    User findFirstByUtilizator(String username);
}
