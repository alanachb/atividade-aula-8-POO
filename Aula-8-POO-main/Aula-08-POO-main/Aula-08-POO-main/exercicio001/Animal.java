package exercicio001;

abstract class Animal {
 String nome;

 Animal(String nome) {
 this.nome = nome;
 }

// Método abstrato (sem corpo)
abstract void emitirSom();

 // Método concreto (com corpo)
 void dormir() {
 System.out.println(nome + " está dormindo...");
 }

 }
