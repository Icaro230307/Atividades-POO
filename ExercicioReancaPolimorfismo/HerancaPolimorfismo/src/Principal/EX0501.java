package Principal;

import Model.Contribuinte;
import Model.Pfisica;
import Model.Pjuridica;

public class EX0501 {

    public static void main(String[] args) {

        
        Pfisica f1 = new Pfisica(
            "Joao",
            1200,
            "123.456.789-00"
        );

        Pfisica f2 = new Pfisica(
                "Maria",
                2500,
                "987.654.321-00"
            );

        Pjuridica j1 = new Pjuridica(
                "Empresa X",
                10000,
                "11.111.111/0001-11"
            );
            
            System.out.println(
                f1.getNome() + " - Imposto: " + f1.calcImposto()
            );
            
            System.out.println(
                f2.getNome() + " - Imposto: " + f2.calcImposto()
            );
            
            System.out.println(
                j1.getNome() + " - Imposto: " + j1.calcImposto()
            );

            Contribuinte[] lista = new Contribuinte[3];
            lista[0] = f1;
            lista[1] = f2;
            lista[2] = j1;

            System.out.println("\n--- Polimorfismo ---");
            
            for (Contribuinte c : lista) {
                System.out.println(c.getNome() + " - Imposto: " + c.calcImposto());
            }
    }
}