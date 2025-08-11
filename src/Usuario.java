public class Usuario {

    private String nome;
    private double saldo;
    private double ganhosTotais;

    public Usuario(String nome, double saldo) {
        this.nome = nome;
        this.saldo = saldo;
        this.ganhosTotais = 0;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void debitarSaldo(double valor) {
        this.saldo -= valor;
    }

    public void creditarSaldo(double valor) {
        this.saldo += valor;
    }

    public double getGanhosTotais() {
        return ganhosTotais;
    }

    public void descontarAposta(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        } else {
            System.out.println("Valor da aposta inválido ou saldo insuficiente.");
        }
    }

    public void adicionarGanhos(double valor) {
        ganhosTotais += valor;
    }
}
