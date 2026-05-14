import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static List<Carro> carros = new ArrayList<>();
    private static List<Moto> motos = new ArrayList<>();
    private static List<Caminhao> caminhoes = new ArrayList<>();
    private static List<Pessoa> clientes = new ArrayList<>();
    private static List<Venda> vendas = new ArrayList<>();

    public static void main(String[] args) {

        // Dados iniciais (opcional)
        carros.add(new Carro("Chevrolet", "Onix", 2015, "Prata", 45000, 4, "Flex", 200));
        motos.add(new Moto("Kawasaki", "Ninja 900", 2019, "Verde", 55000, 900, true, "Esportiva"));
        caminhoes.add(new Caminhao("Volvo", "FH", 2020, "Branco", 250000, 20.0, 4));

        Scanner scanner = new Scanner(System.in);
        int escolha = -1;

        do {
            try {
                System.out.println("### Menu Concessionaria ###");
                System.out.println("1 - Mostrar Veiculos");
                System.out.println("2 - Comprar Veiculo (cadastrar estoque)");
                System.out.println("3 - Vender Veiculo");
                System.out.println("4 - Cadastrar Cliente");
                System.out.println("5 - Gerar Relatorio de Vendas");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opcao: ");

                escolha = scanner.nextInt();
                scanner.nextLine();
                System.out.println();

                switch (escolha) {
                    case 1:
                        mostrarVeiculos();
                        break;
                    case 2:
                        comprarVeiculo(scanner);
                        break;
                    case 3:
                        venderVeiculo(scanner);
                        break;
                    case 4:
                        cadastrarCliente(scanner);
                        break;
                    case 5:
                        gerarRelatorio();
                        break;
                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;
                    default:
                        System.out.println("Opcao invalida!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Erro: entrada invalida.");
                scanner.nextLine();
            }
        } while (escolha != 0);

        scanner.close();
    }

    private static void mostrarVeiculos() {
        System.out.println("### Carros ###");
        for (Carro c : carros) {
            c.exibirInformacoes();
            System.out.println("----------------------");
        }

        System.out.println("### Motos ###");
        for (Moto m : motos) {
            m.exibirInformacoes();
            System.out.println("----------------------");
        }

        System.out.println("### Caminhoes ###");
        for (Caminhao c : caminhoes) {
            c.exibirInformacoes();
            System.out.println("----------------------");
        }
    }

    private static void comprarVeiculo(Scanner scanner) {
        System.out.println("1 - Carro");
        System.out.println("2 - Moto");
        System.out.println("3 - Caminhao");
        System.out.print("Escolha o tipo: ");

        int tipo = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Marca: ");
        String marca = scanner.nextLine();

        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        System.out.print("Ano: ");
        int ano = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Cor: ");
        String cor = scanner.nextLine();

        System.out.print("Preco: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();

        if (tipo == 1) {
            System.out.print("Numero de portas: ");
            int portas = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Tipo de combustivel: ");
            String combustivel = scanner.nextLine();

            System.out.print("Capacidade do porta-malas: ");
            int portaMalas = scanner.nextInt();
            scanner.nextLine();

            carros.add(new Carro(marca, modelo, ano, cor, preco, portas, combustivel, portaMalas));
        } 
        else if (tipo == 2) {
            System.out.print("Cilindradas: ");
            int cilindradas = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Possui partida eletrica (true/false): ");
            boolean partida = scanner.nextBoolean();
            scanner.nextLine();

            System.out.print("Categoria: ");
            String categoria = scanner.nextLine();

            motos.add(new Moto(marca, modelo, ano, cor, preco, cilindradas, partida, categoria));
        } 
        else if (tipo == 3) {
            System.out.print("Capacidade de carga (toneladas): ");
            double carga = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Quantidade de eixos: ");
            int eixos = scanner.nextInt();
            scanner.nextLine();

            caminhoes.add(new Caminhao(marca, modelo, ano, cor, preco, carga, eixos));
        }

        System.out.println("Veiculo cadastrado com sucesso!");
    }

    private static void venderVeiculo(Scanner scanner) {

        if (clientes.isEmpty()) {
            System.out.println("Nao ha clientes cadastrados.");
            return;
        }

        System.out.println("Clientes:");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + " - " + clientes.get(i).getNome());
        }

        System.out.print("Escolha o cliente: ");
        Pessoa comprador = clientes.get(scanner.nextInt() - 1);
        scanner.nextLine();

        System.out.print("Valor da venda: ");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        if (!carros.isEmpty()) {
            Veiculo veiculo = carros.remove(0);
            vendas.add(new Venda(veiculo, comprador, valor, LocalDateTime.now()));
            System.out.println("Venda realizada com sucesso!");
        } else {
            System.out.println("Nenhum veiculo disponivel.");
        }
    }

    private static void cadastrarCliente(Scanner scanner) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Endereco: ");
        String endereco = scanner.nextLine();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Altura: ");
        double altura = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Peso: ");
        double peso = scanner.nextDouble();
        scanner.nextLine();

        clientes.add(new Pessoa(nome, idade, endereco, telefone, email, altura, peso));
        System.out.println("Cliente cadastrado com sucesso!");
    }

    private static void gerarRelatorio() {
        System.out.println("### Relatorio de Vendas ###");
        for (Venda v : vendas) {
            v.exibirDetalhesVenda();
            System.out.println("----------------------");
        }
    }
}
