package ro.uvt.mixologylab.models;
import ro.uvt.mixologylab.visitors.DrinkElementVisitor;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
public class Cocktail {

    @Id //genereaza id unic pt fiecare cocktail
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String glassType;
    private int iceCubes;

    //legam cocktailul de lista lui de etape/elemente
    //cand salvam sau stergem un cocktail, se salveaza/sterg toate etepele, ingredientele si decorurile lui
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "cocktail_id")
    private List<DrinkElement> stages = new ArrayList<>();

    public Cocktail(String name, String description, String glassType, int iceCubes) {
        this.name = name;
        this.description = description;
        this.glassType = glassType;
        this.iceCubes = iceCubes;
    }

    public void addStage(DrinkElement stage) {
        this.stages.add(stage);
    }

    //putem trimite direct vizitatorul pe un cocktail întreg
    public void accept(DrinkElementVisitor visitor) {
        for (DrinkElement stage : stages) {
            stage.accept(visitor);
        }
    }
}