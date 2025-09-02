package exercicio001;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Animal> animais = new ArrayList<>();

        animais.add(new Cachorro("Pituco"));
        animais.add(new Gato("Jesebel"));

        for (Animal a : animais) {
            System.out.println(a.nome + " faz o som: ");
            a.emitirSom();
        }
    }
}
