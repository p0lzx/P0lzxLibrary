package ma.fahd.library.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data @NoArgsConstructor @AllArgsConstructor
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Document {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO) //Table_per_class should always be auto strategy instead of identity strategy
    private Long isbn;
    private String titre;
}
