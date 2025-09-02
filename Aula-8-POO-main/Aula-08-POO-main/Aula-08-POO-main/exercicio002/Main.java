package exercicio002;

public class Main {

    public static void main(String[] args) {
        Carro c1 = new Carro("Ford", "KA");
        Moto m1 = new Moto("Honda", "biz");

        c1.exibirDados();
        c1.Acelerar();

        m1.exibirDados();
        m1.Acelerar();
        
    }
    
}
