import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Elevador elevador = new Elevador();

        int opcao;

        do {
            System.out.println("\n=== ELEVADOR ===");
            System.out.println("1 - Subir");
            System.out.println("2 - Descer");
            System.out.println("3 - Abrir porta");
            System.out.println("4 - Fechar porta");
            System.out.println("5 - Mostrar andar atual");
            System.out.println("6 - Ir para um andar");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    elevador.subir();
                    break;

                case 2:
                    elevador.descer();
                    break;

                case 3:
                    elevador.abrirPorta();
                    break;

                case 4:
                    elevador.fecharPorta();
                    break;

                case 5:
                    elevador.mostrarAndarAtual();
                    elevador.statusPorta();
                    break;

                case 6:
                    System.out.print("Digite o andar (0 a 4): ");
                    int destino = sc.nextInt();
                    elevador.irParaAndar(destino);
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        sc.close();
    }
}