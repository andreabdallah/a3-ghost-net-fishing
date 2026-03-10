package fallstudie;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

@Named
@ApplicationScoped
public class GeisternetzListe implements Serializable {
    private List<Geisternetz> liste = new ArrayList<>();
    private int idCounter = 1; 

    public GeisternetzListe() {
        // Auch die Initial-Daten brauchen IDs für die Bergung!
        addNetz(new Geisternetz(53, 91396, 7, 90593, "klein"));
        addNetz(new Geisternetz(53, 87578, 8, 10063, "mittelgross"));
        addNetz(new Geisternetz(53, 86160, 8, 86432, "gross"));
        addNetz(new Geisternetz(54, 41441, 8, 86549, "gross"));
        addNetz(new Geisternetz(55, 41335, 20, 22748, "gross"));
        addNetz(new Geisternetz(55, 93384, -1, 67210, "gross"));
    }

    public List<Geisternetz> getListe() {
        return liste;
    }
    
    public void addNetz(Geisternetz netz) {
        // 1. Zuerst die ID vergeben
        netz.setId(idCounter++);
        
        // 2. Nur EINMAL hinzufügen (an Position 0 für "neueste zuerst")
        this.liste.add(0, netz);
    }
}