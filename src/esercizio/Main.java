package esercizio;

public class Main {
    public static void main(String[] args) {

        ParcoAuto parco = new ParcoAuto();
        Auto v1 = new Auto("AB123CD", "Fiat Panda", 2018, "Bianco", 45000, 5);
        Auto v2 = new Auto("EF456GH", "Volkswagen Golf", 2021, "Nero", 15000, 3);
        Moto v3 = new Moto("XY987ZT", "Yamaha MT-07", 2020, "Blu", 12000, 700);
        Moto v4 = new Moto("LM321OP", "Honda Hornet", 2019, "Rosso", 18000, 750);
        Camion v5 = new Camion("TR456GH", "Iveco Stralis", 2015, "Rosso", 200000, 120);
        parco.aggiungiVeicolo(v1);
        parco.aggiungiVeicolo(v2);
        parco.aggiungiVeicolo(v3);
        parco.aggiungiVeicolo(v4);
        parco.aggiungiVeicolo(v5);
        
        System.out.println("=== LISTA COMPLETA VEICOLI ===");
        parco.stampaListaVeicoli();

        System.out.println("=== TEST METODI ===");
        parco.eseguiManutenzione(v1);
        parco.eseguiManutenzione(v3);
        parco.eseguiManutenzione(v5);

        System.out.println("======");
        parco.mostraCaricoMassimo(v5);

        System.out.println("======");
        v1.avvia();
        v1.accelera();
        v2.accelera();
        v3.accelera();
        v4.decelera();
        v5.decelera();
        v1.decelera();
    }
}
