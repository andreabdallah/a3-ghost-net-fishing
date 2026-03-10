package fallstudie;

import java.io.Serializable;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class BergungController implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer gewähltesNetzId; // Gebunden an f:viewParam [cite: 2026-01-10]
    private Geisternetz gewähltesNetz;
    private Person berger = new Person();
    
    @Inject
    private GeisternetzListe geisternetzListe;

    /**
     * Wird durch f:viewAction aufgerufen, sobald die ID gesetzt wurde. [cite: 2026-01-10]
     */
    public void laden() {
        if (gewähltesNetzId != null) {
            gewähltesNetz = geisternetzListe.getListe().stream()
                            .filter(n -> n.getId() == gewähltesNetzId)
                            .findFirst()
                            .orElse(null);
        }
    }

    public String registrieren() {
        if (gewähltesNetz != null) {
            gewähltesNetz.setBergendePerson(berger);
            gewähltesNetz.setNetzstatus(Geisternetz.STATUS_BERGUNG);
        }
        return "netzfund-liste.xhtml?faces-redirect=true";
    }

    // --- Getter und Setter ---
    public Integer getGewähltesNetzId() { return gewähltesNetzId; }
    public void setGewähltesNetzId(Integer id) { this.gewähltesNetzId = id; }

    public Geisternetz getGewähltesNetz() { return gewähltesNetz; }
    public Person getBerger() { return berger; }
}