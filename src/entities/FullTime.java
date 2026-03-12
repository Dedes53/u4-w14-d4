package entities;

public class FullTime extends Dipendente {
    public FullTime(double stipendio, Dipartimento dipartimento) {
        super(stipendio, dipartimento);
    }

    @Override
    public double calcolaSalario() {
        return this.stipendio;
    }
}
