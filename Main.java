// CLASSE: ContaBancaria representa uma conta bancária genérica
class ContaBancaria {
protected double saldo;
    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Depósito realizado. Saldo: R$ " + saldo);
    }
}

// HERANÇA: ContaPoupanca herda de ContaBancaria
class ContaPoupanca extends ContaBancaria {
}

// HERANÇA: ContaCorrente herda de ContaBancaria
class ContaCorrente extends ContaBancaria {
    // SOBRESCRITA: ContaCorrente redefine o método depositar
    @Override
    public void depositar(double valor) {
        super.depositar(valor - 1.00);
        System.out.println("Foi descontada uma taxa de R$ 1,00.");
    }
}

// CLASSE: Main contém o ponto de entrada do programa
public class Main {
    public static void main(String[] args) {
        // CRIAÇÃO DE OBJETO: instanciando uma ContaPoupanca
        ContaPoupanca poupanca = new ContaPoupanca();

        // CRIAÇÃO DE OBJETO: instanciando uma ContaCorrente
        ContaCorrente corrente = new ContaCorrente();

        // POLIMORFISMO: referência da superclasse apontando para um objeto da subclasse
        ContaBancaria contaPolimorfica = new ContaCorrente();

        poupanca.depositar(100.00);
        corrente.depositar(100.00);
    }
}