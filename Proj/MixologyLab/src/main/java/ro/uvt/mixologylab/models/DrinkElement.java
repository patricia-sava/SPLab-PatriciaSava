package ro.uvt.mixologylab.models;

import ro.uvt.mixologylab.visitors.DrinkElementVisitor;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity

//se va face un tabel mare numit DRINK_ELEMENT unde punem ce au in comun (id si name)
//pentru detaliile specifice se va face cate un tabel mic separat (lichide, actiuni si decoruri)
@Inheritance(strategy = InheritanceType.JOINED)

//cum comunica pagina web cu java:
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type") //se uita la eticheta type din textul primit de pe site
@JsonSubTypes({
        @JsonSubTypes.Type(value = PrepStage.class, name = "stage"), //creeaza o etapa
        @JsonSubTypes.Type(value = LiquidIngredient.class, name = "ingredient"), //creeaza un lichid
        @JsonSubTypes.Type(value = MixAction.class, name = "action"), //creeaza o actiune
        @JsonSubTypes.Type(value = GarnishItem.class, name = "garnish") //creeaza un decor
})
@Data
@NoArgsConstructor

//clasa parinte
public abstract class DrinkElement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    public DrinkElement(String name) {
        this.name = name;
    }

    public abstract void accept(DrinkElementVisitor visitor);
}
