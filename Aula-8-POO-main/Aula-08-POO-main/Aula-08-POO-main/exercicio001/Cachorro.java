package exercicio001;

class Cachorro extends Animal {
 Cachorro(String nome) { super(nome); }
 @Override
 void emitirSom() {
 System.out.println("Au au");
 }
}