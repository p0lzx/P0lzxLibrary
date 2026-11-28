package ma.fahd.library.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.fahd.library.repositories.LivreRepo;
import org.hibernate.annotations.IdGeneratorType;

@Entity // To indicate that it's a jpa persistent entity -- what is jpa entity? -> java class that maps to a relational DB
// and what is persistent entity? -> each saved instance corresponds to a row
@Data @AllArgsConstructor @NoArgsConstructor //why do we initialize constructors ?
public class Livre{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY) // Identity is simplest to use but not optimal
    private Long isbn;
    private String titre;

}
