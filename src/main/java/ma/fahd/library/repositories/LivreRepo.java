package ma.fahd.library.repositories;

import ma.fahd.library.entities.Livre;
import org.springframework.data.jpa.repository.JpaRepository; // the most general repo (NB: only used in Data JPA context)
import org.springframework.data.repository.CrudRepository; // is also usable for crud operations (used in Data common and more particular(bad) than jparepo)
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

@RepositoryRestResource(collectionResourceRel = "livre", path="book")
@Repository
public interface LivreRepo extends JpaRepository<Livre,Long> { // interface for database operations on the Livre entity. (save, add, find...)
    Livre findByTitre(String titre);
}
