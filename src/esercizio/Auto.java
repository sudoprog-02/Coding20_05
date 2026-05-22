package esercizio;

public class Auto extends Veicolo implements Manutenzione {

    private int numeroPorte;
    
    public Auto() {
    	
    }

    public Auto(String targa, String modello, int anno, String colore, double kmPercorsi, int numeroPorte) {
        super(targa, modello, anno, colore, kmPercorsi);
        this.numeroPorte=numeroPorte;
    }
    
    public int getNumeroPorte() {
		return numeroPorte;
	}

	public void setNumeroPorte(int numeroPorte) {
		this.numeroPorte = numeroPorte;
	}
	
	@Override
	public String toString() {
	    return super.toString() +
	           "\nNumero porte: " + numeroPorte;
	}

	@Override
    public void accelera() {
        System.out.println("L'auto accelera dolcemente.");
    }

    @Override
    public void decelera() {
        System.out.println("L'auto rallenta gradualmente.");
    }

    @Override
    public void manutenzioneOrdinaria() {
        System.out.println("Cambio olio e controllo freni per l'auto "+super.getModello()+
        		" targa "+super.getTarga()+".");
    }
    
    
}