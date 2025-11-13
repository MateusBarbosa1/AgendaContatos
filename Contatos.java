import java.io.*;

public class Contatos {

    public Contatos() {

    }
    public void adicionarContato(String nome,long numero,String email) {
        try {
            FileWriter arquivo = new FileWriter("contatos.txt", true);
            BufferedWriter escrever = new BufferedWriter(arquivo);
    
            escrever.write(nome + " | " + numero + " | " + email);
            escrever.newLine();

            escrever.close();
        } catch(IOException err) {
            System.out.println(err);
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
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
}