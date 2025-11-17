import java.io.*;

public class Contatos {

    public Contatos() {}

    public void adicionarContato(String nome, long numero, String email) {
        try {
            FileWriter arquivo = new FileWriter("contatos.txt", true);
            BufferedWriter escrever = new BufferedWriter(arquivo);

            escrever.write(nome + " | " + numero + " | " + email);
            escrever.newLine();

            escrever.close();
        } catch (IOException err) {
            System.out.println("Erro ao adicionar contato: " + err.getMessage());
        }
    }

    public void lerContatos() {
        try {
            FileReader arquivo = new FileReader("contatos.txt");
            BufferedReader lerArquivo = new BufferedReader(arquivo);

            String linha = lerArquivo.readLine();

            while (linha != null) {
                System.out.println(linha);
                linha = lerArquivo.readLine();
            }

            lerArquivo.close();
        } catch (IOException e) {
            System.out.println("Erro ao ler contatos: " + e.getMessage());
        }
    }

    public void excluirContato(String nome) {
        File arquivoOriginal = new File("contatos.txt");
        File arquivoTemporario = new File("contatos_temp.txt");

        try {
            BufferedReader leitor = new BufferedReader(new FileReader(arquivoOriginal));
            BufferedWriter escritor = new BufferedWriter(new FileWriter(arquivoTemporario));

            String linha;
            boolean removido = false;

            while ((linha = leitor.readLine()) != null) {
                if (!linha.startsWith(nome + " |")) {
                    escritor.write(linha);
                    escritor.newLine();
                } else {
                    removido = true;
                }
            }

            leitor.close();
            escritor.close();

            if (arquivoOriginal.delete()) {
                arquivoTemporario.renameTo(arquivoOriginal);
            }

            if (removido) {
                System.out.println("Contato \"" + nome + "\" removido com sucesso!");
            } else {
                System.out.println("Contato \"" + nome + "\" não encontrado.");
            }

        } catch (IOException e) {
            System.out.println("Erro ao excluir contato: " + e.getMessage());
        }
    }
}
