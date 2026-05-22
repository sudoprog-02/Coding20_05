package esercizio;

public class Camion extends Veicolo implements Manutenzione, Carico {

    private int portataMassima;
    
    public Camion() {
    	
    }

    public Camion(String targa, String modello, int anno, String colore, double kmPercorsi, int portataMassima) {
        super(targa, modello, anno, colore, kmPercorsi);
        this.portataMassima = portataMassima;
    }
    
    public double getPortataMassima() {
		return portataMassima;
	}
    
    public void setPortataMassima(int portataMassima) {
		this.portataMassima = portataMassima;
	}
    
    @Override
    public String toString() {
        return super.toString() +
               "\nPortata massima: " + portataMassima + " ton";
    }

    @Override
    public void accelera() {
        System.out.println("Il camion accelera lentamente.");
    }

    @Override
    public void decelera() {
        System.out.println("Il camion rallenta con il freno motore.");
    }

    @Override
    public void manutenzioneOrdinaria() {
        System.out.println("Controllo pneumatici e cambio olio del camion "+super.getModello()+
        		" targa "+super.getTarga()+".");
    }

    @Override
    public int caricoMassimo() {
        return portataMassima;
    }
}
