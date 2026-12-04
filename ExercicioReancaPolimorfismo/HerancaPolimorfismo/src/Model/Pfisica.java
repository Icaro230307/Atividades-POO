package Model;

public class Pfisica extends Contribuinte {

    protected String cpf;

    public Pfisica(String n, double r, String c) {

        super(n, r);

        this.cpf = c;
    }

    @Override
    public double calcImposto() {

        if (rendaBruta < 1400) {
            return 0;

        } else if (rendaBruta < 2100) {
            return rendaBruta * 0.10;

        } else if (rendaBruta < 2800) {
            return rendaBruta * 0.15;

        } else if (rendaBruta < 3600) {
            return rendaBruta * 0.25;

        } else {
            return rendaBruta * 0.30;
        }
    }
}