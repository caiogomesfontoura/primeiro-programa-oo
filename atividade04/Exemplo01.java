// Classe abstrata: define uma base para os meios de pagamento.
abstract class MeioDePagamento {
    protected double valor;

    public MeioDePagamento(double valor) {
        this.valor = valor;
    }

    // Método abstrato: deve ser implementado pelas subclasses.
    public abstract void pagar();
}

public class Exemplo01 {
    public static void main(String[] args) {
        System.out.println("Teste");
    }
}