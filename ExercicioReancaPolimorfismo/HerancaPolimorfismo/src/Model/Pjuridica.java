package Model;

public class Pjuridica extends Contribuinte {

    protected String cnpj;

    public Pjuridica(String n, double r, String c) {

        super(n, r);

        this.cnpj = c;
    }

    @Override
    public double calcImposto() {
        return rendaBruta * 0.10;
        
    }
    
}
