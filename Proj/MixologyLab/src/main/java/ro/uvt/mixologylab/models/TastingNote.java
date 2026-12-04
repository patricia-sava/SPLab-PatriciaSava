package ro.uvt.mixologylab.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class TastingNote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String author;
    private int rating; //nota de la 1 la 5 stele
    private String comment;

    @ManyToOne //mai multe recenzii apartin unui cocktail
    @JoinColumn(name = "cocktail_id")
    @JsonIgnore //Când trimitem un cocktail ca JSON, oprește o buclă infinită
    private Cocktail cocktail;

    public TastingNote(String author, int rating, String comment, Cocktail cocktail) {
        this.author = author;
        this.rating = rating;
        this.comment = comment;
        this.cocktail = cocktail;
    }
}