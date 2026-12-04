package ro.uvt.mixologylab.models;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity //tabelul MIX_ACTION
//generare getteri, setteri si constructorul gol
@Data
@NoArgsConstructor

@EqualsAndHashCode(callSuper = true) //pt comparatie

public class MixAction extends DrinkElement {

    private String instruction;
    private int durationSeconds;

    public MixAction(String name, String instruction, int durationSeconds) {
        super(name); //trimite numele actiunii la cls parinte
        this.instruction = instruction;
        this.durationSeconds = durationSeconds;
    }
}