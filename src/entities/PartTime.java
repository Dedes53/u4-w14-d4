package entities;

public class PartTime extends Dipendente {

    private double oreLavorate;

    public PartTime(double stipendio, Dipartimento dipartimento) {
        super(stipendio, dipartimento);
        this.oreLavorate = 0;
    }

    public void aggiungiOre(double ore) {
        if (ore > 0) this.oreLavorate += ore;
        else System.out.println("Non si può inserire un numero di ore lavorate negativo!");
    }

    @Override
    public double calcolaSalario() {
        return oreLavorate * this.stipendio;
    }

    @Override
    public String toString() {
        return "Dipendente{" +
                "matricola=" + this.getMatricola() +
                ", stipendio=" + this.calcolaSalario() +
                ", dipartimento=" + this.getDipartimento() +
                '}';
    }
}
