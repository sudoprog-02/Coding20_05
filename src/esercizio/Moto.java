package esercizio;

public class Moto extends Veicolo implements Manutenzione {

    private int cilindrata;
    
    public Moto() {
    	
    }

    public Moto(String targa, String modello, int anno, String colore, double kmPercorsi, int cilindrata) {
        super(targa, modello, anno, colore, kmPercorsi);
        this.cilindrata = cilindrata;
    }
    
    public int getCilindrata() {
		return cilindrata;
	}
    
    public void setCilindrata(int cilindrata) {
		this.cilindrata = cilindrata;
	}

    @Override
    public void accelera() {
        System.out.println("La moto accelera rapidamente.");
    }

    @Override
    public void decelera() {
        System.out.println("La moto rallenta con il freno motore.");
    }

    @Override
    public void manutenzioneOrdinaria() {
        System.out.println("Controllo catena e pressione gomme per la moto "+super.getModello()+
        		" targa "+super.getTarga()+".");
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nCilindrata: " + cilindrata + " cc";
    }
}
