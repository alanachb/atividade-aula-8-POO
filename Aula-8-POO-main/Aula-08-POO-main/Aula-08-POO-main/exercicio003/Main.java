package exercicio003;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Gerente("Pedrinho", 1000));
        funcionarios.add(new Vendedor("Kakazinha", 800));

        for (Funcionario f : funcionarios) {
            System.out.println(f.nome + " - Bônus: R$ " + f.calcularBonus());
        }
    }
}
