package esercizio;
import java.util.List;
import java.util.ArrayList;

public class ParcoAuto {

    private List<Veicolo> veicoli = new ArrayList<>();
    
    public ParcoAuto() {
    	
	}
    
    public ParcoAuto(List<Veicolo> veicoli) {
    	this.veicoli=veicoli;
    }
    
    public List<Veicolo> getVeicoli() {
		return veicoli;
	}
    
    public void setVeicoli(List<Veicolo> veicoli) {
		this.veicoli = veicoli;
	}

    public void aggiungiVeicolo(Veicolo v) {
        veicoli.add(v);
    }
    
    public void rimuoviVeicolo(Veicolo v) {
    	veicoli.remove(v);
    }

    public void mostraCaricoMassimo(Carico c) {
        System.out.println("Carico massimo: " + c.caricoMassimo() + " tonnellate.");
    }

    public void eseguiManutenzione(Manutenzione m) {
        m.manutenzioneOrdinaria();
    }
    
    public void stampaListaVeicoli() {
        for (Veicolo veicolo : veicoli) {
            System.out.println("--" + veicolo.getClass().getSimpleName() +"--");
            System.out.println(veicolo);
            System.out.println();
        }
    }

}