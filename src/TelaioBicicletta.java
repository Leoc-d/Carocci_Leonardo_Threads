/**
 * @author Carocci Leonardo 5DINF
 * @version 1.0
 *
 * <p>
 * Questa Classe estende Thread e simula la creazione del telaio di una bicicletta
 * mostrando a schermo la percentuale di completamento
 */
public class TelaioBicicletta extends Thread {
    private final int numBici;

    public TelaioBicicletta(int numBici){
        this.numBici = numBici;
    }

    public void run(){
        System.out.println("Inizio costruzione telaio della bicicletta " + numBici);
        try {
            Thread.sleep(300);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        for (int i = 1; i <= 10; i++){
            System.out.println("Telaio bici " + numBici + " pronto al " + (i*10) + "%");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Telaio della bici " + numBici + " completato");
    }
}
