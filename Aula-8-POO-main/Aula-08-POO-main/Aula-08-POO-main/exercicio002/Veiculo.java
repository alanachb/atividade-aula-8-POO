package exercicio002;

abstract class Veiculo {

    String marca;
    String modelo;

    Veiculo(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
    }
    
    abstract void Acelerar();

    void exibirDados(){
        System.out.println("A marca do carro é: " + marca + " e o modelo é: " + modelo);
    }
}
