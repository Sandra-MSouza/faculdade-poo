public class ConversorString {

    public static void main(String[] args) {
        String valor = "abc";

        try {
            int numero = Integer.parseInt(valor);
            System.out.println("Número convertido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Erro: valor informado não é um número inteiro válido.");
        }
    }
}

