package ma.fahd.library.repositories;

import ma.fahd.library.entities.Adherent;
import ma.fahd.library.entities.Document;
import org.springframework.data.jpa.repository.JpaRepository; // the most general repo (NB: only used in Data JPA context)
import org.springframework.stereotype.Repository;

@Repository
public interface AdherentRepo extends JpaRepository<Adherent, Integer> { // interface for database operations on the Adherent entity. (save, add, find...)
}
