package ro.uvt.mixologylab.models;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import ro.uvt.mixologylab.visitors.DrinkElementVisitor;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class GarnishItem extends DrinkElement {

    private String imageUrl; // link catre poza decorului
    private String placementNotes; // indicatii despre cum se asaza decorul

    public GarnishItem(String name, String imageUrl, String placementNotes) {
        super(name);
        this.imageUrl = imageUrl;
        this.placementNotes = placementNotes;
    }

    @Override
    public void accept(DrinkElementVisitor visitor) {
        visitor.visit(this);
    }
}