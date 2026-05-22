package esercizio;

public abstract class Veicolo {
	private String targa;
	private String modello;
	private int anno;
	private double kmPercorsi;
	private String colore;
	
	public Veicolo() {
		
	}
	
	public Veicolo(String targa,String modello,int anno,String colore,double kmPercorsi) {
		this.anno=anno;
		this.modello=modello;
		this.targa=targa;
		this.kmPercorsi=kmPercorsi;
		this.colore=colore;
	}
	
	@Override
	public String toString() {
	    return "Targa: " + this.targa +
	           "\nModello: " + this.modello +
	           "\nAnno: " + this.anno +
	           "\nColore: " + this.colore +
	           "\nChilometri percorsi: " + this.kmPercorsi;
	}
	
	public int getAnno() {
		return anno;
	}
	
	public String getModello() {
		return modello;
	}
	
	public String getTarga() {
		return targa;
	}
	
	public double getKmPercorsi() {
		return kmPercorsi;
	}
	
	public void setAnno(int anno) {
		this.anno = anno;
	}
	
	public void setModello(String modello) {
		this.modello = modello;
	}
	
	public void setTarga(String targa) {
		this.targa = targa;
	}
	
	public void setKmPercorsi(double kmPercorsi) {
		this.kmPercorsi = kmPercorsi;
	}

	public String getColore() {
		return colore;
	}

	public void setColore(String colore) {
		this.colore = colore;
	}
	
	public abstract void accelera();
	
	public abstract void decelera();
	
	public void avvia() {
	    System.out.println("Il veicolo è stato avviato.");
	}

}
