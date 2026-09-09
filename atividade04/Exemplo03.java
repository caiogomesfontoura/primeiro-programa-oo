// Classe abstrata: define uma base para os meios de pagamento.
abstract class MeioDePagamento {
    protected double valor;

    public MeioDePagamento(double valor) {
        this.valor = valor;
    }

    // Método abstrato: deve ser implementado pelas subclasses.
    public abstract void pagar();
}

// Subclasse concreta que implementa o método abstrato pagar().
class Cartao extends MeioDePagamento {
    public Cartao(double valor) {
        // Chamada ao construtor da classe pai com super(valor).
        super(valor);
    }

    @Override
    public void pagar() {
        System.out.println("Pagamento de R$ " + valor + " realizado com cartão.");
    }
}

public class Exemplo03 {
    public static void main(String[] args) {
        Cartao cartao = new Cartao(250.00);
        cartao.pagar();
    }
}