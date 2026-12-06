package ma.fahd.library.repositories;

import ma.fahd.library.entities.Document;
import ma.fahd.library.entities.Livre;
import org.springframework.data.jpa.repository.JpaRepository; // the most general repo (NB: only used in Data JPA context)
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepo extends JpaRepository<Document,String> { // interface for database operations on the Document entity. (save, add, find...)
}
