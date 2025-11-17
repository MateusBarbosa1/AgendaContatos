import java.util.*;

class Main {
    public static void main(String[] args) {
        Contatos contatos = new Contatos();

        Scanner scan = new Scanner(System.in);
        Scanner scan_nome = new Scanner(System.in);
        Scanner scan_numero = new Scanner(System.in);
        Scanner scan_email = new Scanner(System.in);


        menu();

        boolean menu = true;
        while (menu == true) {
            System.out.println();
            System.out.print("> ");
            int command = scan.nextInt();

            if(command == 1) {
                System.out.print("Nome: ");
                String nome = scan_nome.nextLine();

                System.out.print("Numero: ");
                long numero = scan_numero.nextLong();

                System.out.print("Email: ");
                String email = scan_email.nextLine();

                contatos.adicionarContato(nome, numero, email);
            } else if(command == 2) {
                contatos.lerContatos();
            } else if(command == 3) {
                System.out.print("Nome: ");
                String nome = scan_nome.nextLine();
                
                contatos.excluirContato(nome);
            } else if(command == 4) {
                System.out.print("\033[H\033[2J");
                menu();
            }
        }
    }

    static void menu() {
        System.out.println("AGENDA DE CONTATOS");
        System.out.println();
        System.out.println("1 - Adicionar Contato");
        System.out.println("2 - Ler Contatos");
        System.out.println("3 - Excluir Contato");
        System.out.println("4 - Limpar");
    }
}