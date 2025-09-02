package exercicio003;

abstract class Funcionario {
    String nome;
    int salario;

    Funcionario(String nome, int salario){
        this.nome =  nome;
        this.salario = salario;
    }

    abstract double calcularBonus();
    
}
