package ma.fahd.library.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
public class Adherent {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int matricule;
    private String nom;
    private String prenom;

}
