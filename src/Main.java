import entities.*;
import interfaces.Worker;

import java.time.LocalDateTime;

public class Main {
    static void main(String[] args) {

        Dirigente dirigenteAmministrativo = new Dirigente(Dipendente.Dipartimento.AMMINISTRAZIONE);
        FullTime fullTime = new FullTime(1500, Dipendente.Dipartimento.VENDITE);
        PartTime partTime = new PartTime(15, Dipendente.Dipartimento.PRODUZIONE);
        partTime.aggiungiOre(200);

        Dipendente[] arrayDipendenti = {dirigenteAmministrativo, fullTime, partTime};

        double totaleStipendi = 0;
        for (Dipendente dipendente : arrayDipendenti) {
            System.out.println(dipendente);
            totaleStipendi += dipendente.calcolaSalario();
        }
//        for (int i = 0; i < arrayDipendenti.length; i++) {
//            System.out.println(arrayDipendenti[i]);
//            totaleStipendi += arrayDipendenti[i].calcolaSalario();
//        }

        System.out.println(totaleStipendi);

        Volontario volontario = new Volontario("Ajeje", 24, "Controllore dei pullman");
        Worker[] workers = {dirigenteAmministrativo, fullTime, partTime, volontario};

        for (Worker worker : workers) {
            worker.checkIn(LocalDateTime.now());
        }
    }
}
