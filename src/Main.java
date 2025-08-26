public class Main{
    public static void main(String[] args) {
        //Aqui, você pode instanciar o quanto quiser

        Gerente g = new Gerente("João", "123.456.789-00", 8000, "TI");
        Estagiario e = new Estagiario("Maria", "987.654.321-00", 1500);

        g.calcularSalario();
        e.calcularSalario();

        g.exibirDados();
        System.out.println(" ");
        e.exibirDados();
    }
}