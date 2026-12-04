package Model;

public class Banco implements OperacoesBanco {

    @Override
    public Correntista encontraCorrentista(
            Correntista todosCorrentistas[],
            String cpfProcurado) {

        for (Correntista c : todosCorrentistas) {

            if (c.getCPFCliente().equals(cpfProcurado)) {
                return c;
            }

        }

        return null;
    }
}