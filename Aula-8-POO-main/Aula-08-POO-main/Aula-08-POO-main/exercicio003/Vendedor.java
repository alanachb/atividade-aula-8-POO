package exercicio003;

public class Vendedor extends Funcionario {
    Vendedor(String nome, int salario){
        super(nome, salario);
    }

    @Override
    public double calcularBonus(){
        return salario + 100;
    }
}
