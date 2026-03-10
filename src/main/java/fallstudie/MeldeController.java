package fallstudie;

import java.io.Serializable;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named
@ViewScoped
public class MeldeController implements Serializable {
	private static final long serialVersionUID = 1L;

	private Geisternetz neuesNetz = new Geisternetz();
	private Person melder = new Person();

	@Inject
	private GeisternetzListe geisternetzliste;

	public String speichern() {
        neuesNetz.setMeldendePerson(melder);
        
        geisternetzliste.addNetz(neuesNetz);
        
        return "auswahl.xhtml?faces-redirect=true";
    }

	public Geisternetz getNeuesNetz() {
		return neuesNetz;
	}

	public Person getMelder() {
		return melder;
	}


}