public class Gerente extends Funcionario {

    private String departamento;
    private static final double bonus = 3500;

    public Gerente(String nome, String cpf, double salario, String departamento) {
        super(nome, cpf, salario);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public void calcularSalario() {
        setSalario(getSalario()+bonus);
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Salario: " + getSalario());
        System.out.println("Departamento: " + this.departamento);
    }
}
