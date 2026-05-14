public class Idade {

    public static void verificarIdade(int idade) {
        if (idade < 0 || idade > 150) {
            throw new IllegalArgumentException("Idade inválida!");
        }
        System.out.println("Idade válida: " + idade);
    }
}

