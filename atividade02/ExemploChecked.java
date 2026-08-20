import java.io.FileReader;
import java.io.FileNotFoundException;

public class ExemploChecked {
    public static void main(String[] args) {
        // try/catch trata a exceção checked FileNotFoundException.
        try {
            // A abertura do arquivo pode lançar uma exceção checked.
            FileReader arquivo = new FileReader("dados.txt");
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado.");
        }
    }
}
/*
 * Atenção
 * Qual foi a principal diferença que você observou ao compilar o exemplo
 * checked e o exemplo unchecked? Anote em
 * uma frase.
 */
// R: Com o TryCath o erro não é na compilação/execução e sim um tratamento de
// erro dentro do código permitindo mais fidelidade e controle ao que está sendo
// programado.