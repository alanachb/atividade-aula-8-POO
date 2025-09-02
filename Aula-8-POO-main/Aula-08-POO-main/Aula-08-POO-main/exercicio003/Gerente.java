package exercicio003;

public class Gerente extends Funcionario {
    Gerente(String nome, int salario){
        super(nome, salario);
    }

    @Override
    public double calcularBonus(){
        return salario * 2;
    }
}
