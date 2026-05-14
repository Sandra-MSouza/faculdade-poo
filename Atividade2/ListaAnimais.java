import java.util.ArrayList;

public class ListaAnimais {
    public static void main(String[] args) {
        ArrayList<Animal> animais = new ArrayList<>();

        animais.add(new Mamifero("Leão", 5, true));
        animais.add(new Ave("Papagaio", 2, 0.4));
        animais.add(new Peixe("Salmão", 1, "Doce"));

        for (Animal a : animais) {
            a.emitirSom();
        }
    }
}
