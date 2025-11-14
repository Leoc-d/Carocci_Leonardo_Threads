import java.util.ArrayList;
import java.util.Scanner;

/**
 * @author Carocci Leonardo 5CINF
 * @version 1.0
 *
 * <p>
 * Questa classe gestisce la creazione di una o più biciclette, composte da telaio, ruote,
 *  mostrando a schermo la percentuale di completamento di ciascuna
 * componente della bicicletta e infine, la percentuale di completamento dell'assemblaggio
 * della bicicletta stessa.
 */
public class ProcessoBicicletta {
    public static void main(String[] args) {
        Scanner inputUtente = new Scanner(System.in);
        System.out.print("Inserire il numero di biciclette da produrre: ");
        int numBiciclette = inputUtente.nextInt();
        for (int i = 1; i <= numBiciclette; i++){
            ArrayList<Thread> processiInEsec = new ArrayList<>();
            RuotaBicicletta ruotaAnteriore = new RuotaBicicletta(i, "anteriore");
            RuotaBicicletta ruotaPosteriore = new RuotaBicicletta(i, "posteriore");
            TelaioBicicletta telaio = new TelaioBicicletta(i);
            processiInEsec.add(ruotaAnteriore);
            processiInEsec.add(ruotaPosteriore);
            processiInEsec.add(telaio);

            for (int j = 0; j < processiInEsec.size(); j++ )
                processiInEsec.get(j).start();
            for (int k = 0; k < processiInEsec.size(); k++){
                try{
                    processiInEsec.get(k).join();
                }catch (InterruptedException e){
                    throw new RuntimeException(e);
                }
            }
            System.out.println("Assemblo le varie parti della bicicletta");
            for (int l = 1; l <= 10; l++){
                System.out.println("Bicicletta numero " + i + " assemblata al " + (l*10) + "%");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
