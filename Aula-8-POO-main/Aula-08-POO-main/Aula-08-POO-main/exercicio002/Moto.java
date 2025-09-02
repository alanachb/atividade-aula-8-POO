package exercicio002;

public class Moto extends Veiculo {
    public Moto(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void Acelerar() {
        System.out.println("A moto está acelerando!");
    }

 }

