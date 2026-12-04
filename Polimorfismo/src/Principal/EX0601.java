package Principal;

import Model.Banco;
import Model.Correntista;
import Model.Movimento;

public class EX0601 {

    public static void main(String[] args) {

        Correntista[] correntistas = new Correntista[3];

        correntistas[0] = new Correntista("111", 1000);
        correntistas[1] = new Correntista("222", 2000);
        correntistas[2] = new Correntista("333", 3000);

        Movimento[] movimentos = new Movimento[3];

        movimentos[0] = new Movimento("111", 500);
        movimentos[1] = new Movimento("222", -300);
        movimentos[2] = new Movimento("333", 1000);

        Banco banco = new Banco();

        for (Movimento m : movimentos) {

    Correntista c = banco.encontraCorrentista(
            correntistas,
            m.getCPFCCorrentista()
    );

    if (c != null) {

        c.setSaldo(
                c.getSaldo() +
                m.getValorMovimento()
        );
    }
}

System.out.println("Saldos atualizados:");

for (Correntista c : correntistas) {

    System.out.println(
            "CPF: " +
            c.getCPFCliente() +
            " - Saldo: " +
            c.getSaldo()
    );

}

    }
}