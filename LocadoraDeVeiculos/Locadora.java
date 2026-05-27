import java.util.ArrayList;

public class Locadora {
    private String nome;
    private ArrayList<Veiculo> carros;
    private ArrayList<Pessoa> clientes;
    private ArrayList<Emprestimo> emprestimos;

    public void cadastrarCliente(Pessoa cliente) {
    this.clientes.add(cliente); 
}

public void realizarEmprestimo(Veiculo v, Pessoa c) {
    Emprestimo novo = new Emprestimo(v, c);
    this.emprestimos.add(novo); 
}

    public Locadora(String nome) {
        this.nome = nome;
        this.carros = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public void cadastrarVeiculo(Veiculo v) {
        carros.add(v);
    }

    public void finalizarEmprestimo(Emprestimo e, int totalRenovacoes) {
        double total = e.getVeiculo().calcularValorTotal(totalRenovacoes);
        System.out.println("Valor total a pagar: R$ " + total);
        e.setAtivo(false);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Veiculo> getCarros() {
        return carros;
    }

    public void setCarros(ArrayList<Veiculo> carros) {
        this.carros = carros;
    }

    public ArrayList<Pessoa> getClientes() {
        return clientes;
    }

    public void setClientes(ArrayList<Pessoa> clientes) {
        this.clientes = clientes;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void setEmprestimos(ArrayList<Emprestimo> emprestimos) {
        this.emprestimos = emprestimos;
    }
}