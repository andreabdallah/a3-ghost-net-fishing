package fallstudie;

import java.io.Serializable;

import jakarta.inject.Named;
import jakarta.persistence.Entity;

@Named
@Entity
public class Geisternetz implements Serializable {

	public static final String STATUS_GEMELDET = "gemeldet";
	public static final String STATUS_BERGUNG = "Bergung bevorstehend";
	public static final String STATUS_GEBORGEN = "geborgen";
	public static final String STATUS_VERSCHOLLEN = "verschollen";

	private int id;
	private int breit1; // -90 bis 90
	private int breit2;
	private int lang1; // -180 bis 180
	private int lang2;
	private String netzgroesse;
	private String netzstatus;
	private Person meldendePerson;
	private Person bergendePerson;

	public Geisternetz() {
		this.netzstatus = STATUS_GEMELDET;

	}

	public Geisternetz(int breit1, int breit2, int lang1, int lang2, String netzgroesse) {
		this.breit1 = breit1;
		this.breit2 = breit2;
		this.lang1 = lang1;
		this.lang2 = lang2;
		this.netzgroesse = netzgroesse;
		this.netzstatus = STATUS_GEMELDET;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getBreit1() {
		return breit1;
	}

	public void setBreit1(int breit1) {
		this.breit1 = breit1;
	}

	public int getBreit2() {
		return breit2;
	}

	public void setBreit2(int breit2) {
		this.breit2 = breit2;
	}

	public int getLang1() {
		return lang1;
	}

	public void setLang1(int lang1) {
		this.lang1 = lang1;
	}

	public int getLang2() {
		return lang2;
	}

	public void setLang2(int lang2) {
		this.lang2 = lang2;
	}

	public String getNetzgroesse() {
		return netzgroesse;
	}

	public void setNetzgroesse(String netzgroesse) {
		this.netzgroesse = netzgroesse;
	}

	public String getNetzstatus() {
		return netzstatus;
	}

	public void setNetzstatus(String netzstatus) {
		this.netzstatus = netzstatus;
	}

	public Person getMeldendePerson() {
		return meldendePerson;
	}

	public void setMeldendePerson(Person meldendePerson) {
		this.meldendePerson = meldendePerson;
	}

	public Person getBergendePerson() {
		return bergendePerson;
	}

	public void setBergendePerson(Person bergendePerson) {
		this.bergendePerson = bergendePerson;
	}
	
	// Infotext für kleines Icon neben dem Status
	public String getStatusBeschreibung() {
	    if (this.netzstatus == null) {
	        return "";
	    }
	    
	    switch (this.netzstatus) {
	        case STATUS_GEMELDET:
	            return "Eine meldende Person hat das Geisternetz im System erfasst.";
	        case STATUS_BERGUNG:
	            return "Eine bergende Person hat die Bergung angekündigt.";
	        case STATUS_GEBORGEN:
	            return "Eine bergende Person hat das Geisternetz erfolgreich geborgen.";
	        case STATUS_VERSCHOLLEN:
	            return "Eine beliebige Person hat festgestellt, dass das Geisternetz am gemeldeten Standort nicht auffindbar ist.";
	        default:
	            return "";
}
	}

}