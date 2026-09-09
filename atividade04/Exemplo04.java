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
class Boleto extends MeioDePagamento {
    public Boleto(double valor) {
        // Chamada ao construtor da classe pai com super(valor).
        super(valor);
    }

    @Override
    public void pagar() {
        System.out.println("Boleto de R$ " + valor + " gerado.");
    }
}

public class Exemplo04 {
    public static void main(String[] args) {
        Boleto boleto = new Boleto(80.00);
        boleto.pagar();
    }
}