class ContaBancaria {
    protected double saldo;

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {
        if (valor > saldo) {
            // throw lança uma exceção quando o saque excede o saldo.
            // IllegalArgumentException é uma exceção unchecked.
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        saldo -= valor;
    }
}

public class Exemplo01 {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.depositar(100.00);
        // try/catch tenta executar o saque e trata a exceção unchecked.
        try {
            conta.sacar(500.00);
        } catch (IllegalArgumentException excecao) {
            System.out.println("Erro: " + excecao.getMessage());
        }
        System.out.println("Saldo final: " + conta.saldo);
    }
}