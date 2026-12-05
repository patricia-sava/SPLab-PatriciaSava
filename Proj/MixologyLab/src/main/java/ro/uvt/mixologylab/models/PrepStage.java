package ro.uvt.mixologylab.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import ro.uvt.mixologylab.visitors.DrinkElementVisitor;

//ramura (nod compus)
//contine o lista de DrinkElement
//poate contine lichide, decoruri, actiuni sau alte sub-etape


@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class PrepStage extends DrinkElement {

    private int stageOrder; //retinem ordinea etapelor

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true) //o etapa contine mai multe elemente
    @JoinColumn(name = "parent_stage_id") //Creează o coloană parent_stage_id în tabelul DRINK_ELEMENT prin care fiecare element știe de ce etapă aparține
    private List<DrinkElement> elements = new ArrayList<>();

    public PrepStage(String name, int stageOrder) {
        super(name);
        this.stageOrder = stageOrder;
    }

    public void addElement(DrinkElement element) {
        this.elements.add(element);
    }

    //vizitatorul parcurge arborele trecand prin fiecare element din lista
    @Override
    public void accept(DrinkElementVisitor visitor) {
        visitor.visit(this);
        for (DrinkElement element : elements) {
            element.accept(visitor);
        }
    }
}
