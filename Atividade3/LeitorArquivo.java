import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LeitorArquivo {

    public static void lerArquivo(String caminho) {
        try {
            File arquivo = new File(caminho);
            Scanner sc = new Scanner(arquivo);
            System.out.println("Arquivo encontrado!");
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Erro: arquivo não encontrado.");
        }
    }
}
