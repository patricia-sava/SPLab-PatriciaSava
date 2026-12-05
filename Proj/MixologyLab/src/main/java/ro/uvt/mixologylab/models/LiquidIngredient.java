package ro.uvt.mixologylab.models;
import ro.uvt.mixologylab.visitors.DrinkElementVisitor;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

// baza de date va creea un tabel numit LIQUID_INGREDIENT în care să salveze aceste lichide
@Entity

// Generează automat în fundal metodele getVolumeMl(), setVolumeMl(), getAbvPercentage(), setAbvPercentage()
// și constructorul gol cerut de baza de date
@Data
@NoArgsConstructor

//pe langa ml si alcool, se verifica pt comparatie si id si name
@EqualsAndHashCode(callSuper = true)

public class LiquidIngredient extends DrinkElement {

    private double volumeMl;
    private double abvPercentage;

    public LiquidIngredient(String name, double volumeMl, double abvPercentage) {
        super(name); //trimite numele catre constructorul calsei parinte sa il salveze acolo
        this.volumeMl = volumeMl;
        this.abvPercentage = abvPercentage;
    }

    @Override
    public void accept(DrinkElementVisitor visitor) {
        visitor.visit(this);
    }
}