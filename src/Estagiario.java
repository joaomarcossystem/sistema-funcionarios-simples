public class Estagiario extends Funcionario{

    public Estagiario(String nome, String cpf, double salario) {
        super(nome, cpf, salario);
    }
    private static final double bonus = 700;

    @Override
    public void calcularSalario() {
        setSalario(getSalario()+bonus);
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + getNome());
        System.out.println("CPF: " + getCpf());
        System.out.println("Salario: " + getSalario());
    }
}
