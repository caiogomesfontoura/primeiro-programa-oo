// Exceção customizada; por herdar de RuntimeException, também é unchecked.
class SaldoInsuficienteException extends RuntimeException {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}

class ContaBancaria {
    protected double saldo;

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > saldo) {
            // throw lança a exceção customizada quando não há saldo suficiente.
            throw new SaldoInsuficienteException("Saldo insuficiente");
        }
        saldo -= valor;
    }
}

public class Exemplo02 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.depositar(100.00);
        // try/catch captura e trata a exceção customizada unchecked.
        try {
            conta.sacar(500.00);
        } catch (SaldoInsuficienteException excecao) {
            System.out.println("Erro: " + excecao.getMessage());
        }
        System.out.println("Saldo final: " + conta.saldo);
    }
}