package GYM.Backend.Repositories;

import GYM.Backend.Entites.Classes;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClassesRepository extends JpaRepository<Classes,Long> {
    Optional<Classes> findById(long class_id);
}
