import structures.Fila;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fila<String> f = new Fila<>();
        StringBuilder sb = new StringBuilder()
                .append("\n=== MENU FILA ===")
                .append("\n1 - Enqueue (inserir)")
                .append("\n2 - Dequeue (remover)")
                .append("\n3 - Mostrar fila")
                .append("\n0 - Sair")
                .append("\nEscolha: ");

        while (true) {
            System.out.print(sb);
            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.print("Digite o valor: ");
                    String valor = sc.nextLine();
                    f.enqueue(valor);
                    System.out.println("Inserido!");
                    break;

                case 2:
                    Object removido = f.dequeue().toString();
                    if (removido != null) {
                        System.out.println("Removido: " + removido);
                    } else {
                        System.out.println("Fila vazia!");
                    }
                    break;

                case 3:
                    System.out.println("Fila atual: " + f);
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    sc.close();
                    return;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
