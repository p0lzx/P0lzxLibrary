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
    @GeneratedValue(strategy= GenerationType.IDENTITY) //Identity: ID is known after the insert execution
    //insertions par unité (contrairement à sequence où l'insertion est en lot -- 50 entrées en une seule opération d'insertion
    //identity utilisée avec mysql
    private int matricule;
    private String nom;
    private String prenom;

}
