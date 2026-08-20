// AutoCloseable permite que a conexão seja fechada automaticamente.
class ConexaoSimulada implements AutoCloseable {
    public ConexaoSimulada() {
        System.out.println("Conexão aberta.");
    }

    public void executar() {
        System.out.println("Executando operação...");
    }

    @Override
    public void close() {
        System.out.println("Conexão fechada.");
    }
}

public class Exemplo03 {
    public static void main(String[] args) {
        // try-with-resources cria o recurso e chama close() ao final do bloco.
        try (ConexaoSimulada conexao = new ConexaoSimulada()) {
            conexao.executar();
        }
    }
}