package fallstudie;

import java.io.Serializable;

import jakarta.inject.Named;
import jakarta.persistence.Entity;

@Named
@Entity
public class Person implements Serializable {
	private String name;
	private String telefon;
	
	public Person () {
		
	}
	
	public Person(String name, String telefon) {
        this.name = name;
        this.telefon = telefon;
    }
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getTelefon() {
		return telefon;
	}
	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}
}
