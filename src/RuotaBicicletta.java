/**
 * @author Carocci Leonardo 5DINF
 * @version 1.0
 *
 * <p>
 * Questa Classe estende Thread e simula la creazione di una ruota di una bicicletta
 * mostrando a schermo la percentuale di completamento
 */
public class RuotaBicicletta extends Thread {
    private final int numBici;
    private final String tipoRuota;

    public RuotaBicicletta(int numBici, String tipoRuota){
        this.numBici = numBici;
        this.tipoRuota = tipoRuota;
    }

    public void run(){
        System.out.println("Inizio costruzione ruota " + tipoRuota + " della bicicletta " + numBici);
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        for (int i = 1; i <= 10; i++){
            System.out.println("Ruota " + tipoRuota + " bici " + numBici + " pronta al " + (i*10) + "%");
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Ruota " + tipoRuota + " della bici " + numBici + " completata");
    }
}