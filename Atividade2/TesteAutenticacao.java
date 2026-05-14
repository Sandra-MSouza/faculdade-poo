import java.util.ArrayList;

public class TesteAutenticacao {
    public static void main(String[] args) {
        ArrayList<Autenticavel> lista = new ArrayList<>();

        lista.add(new Usuario("Sandra", "123"));
        lista.add(new Administrador("Admin", "admin"));

        for (Autenticavel a : lista) {
            System.out.println("Autenticado? " + a.autenticar("123"));
        }
    }
}
