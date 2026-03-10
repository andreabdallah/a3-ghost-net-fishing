package fallstudie;

import java.io.Serializable;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.*;

@Named("controller")
@ViewScoped
public class GeisternetzListeController implements Serializable
{
	@Inject 
	private GeisternetzListe netzliste;
	
//    public String startEdit() {
//        return "editierbar";
//    }
//    
//    public String stopEdit() {
//    	EntityManagerFactory emf = Persistence.createEntityManagerFactory("todoAppPersistenceUnit");
//    	
//    	EntityManager em = emf.createEntityManager();
//        EntityTransaction t = em.getTransaction();
//        t.begin();
//        for (Geisternetz a : netzliste.getListe())
//          em.merge(a);
//        t.commit();
//        return "netzliste";
//    }
}