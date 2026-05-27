public class Emprestimo {
    private Veiculo veiculo;
    private Pessoa cliente;
    private boolean ativo;

    public Emprestimo(Veiculo veiculo, Pessoa cliente) {
        this.veiculo = veiculo;
        this.cliente = cliente;
        this.ativo = true;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public Pessoa getCliente() {
        return cliente;
    }

    public void setCliente(Pessoa cliente) {
        this.cliente = cliente;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}