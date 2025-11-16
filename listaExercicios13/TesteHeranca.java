public class TesteHeranca {
    public static void main(String[] args) {

        System.out.println("====== Dados da Pessoa ======");
        Pessoa pessoa = new Pessoa("Ana silva", "123.456.789-00", 30);
        pessoa.exibirDadosBasicos();
        System.out.println();

    Funcionario funcionario = new Funcionario("Alberto", "534.354.534-66", 40, 534, "Analista");
        System.out.println("====== Dados do Funcionário ======");
        funcionario.exibirDadosBasicos();
        System.out.println("Salrio anual: R$ " + funcionario.calcularSalarioAnual());
        System.out.println();

    Gerente gerente = new Gerente("Beatriz", "987.654.321-00", 35, 1230.00, "Gerente de Vendas", "Ti");
        System.out.println("====== Dados do Gerente ======");
        gerente.exibirDadosBasicos();
        System.out.println("Salrio anual: R$ " + gerente.calcularSalarioAnual());   
        System.out.println();

    }
    
}
