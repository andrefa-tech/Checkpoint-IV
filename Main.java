public class Main {
    public static void main(String[] args) {

        double salarioTeste = 3000.00;

        Funcionario f = new Funcionario(salarioTeste);
        FolhaPagamentoService folhaService = new FolhaPagamentoService();

        folhaService.calcular(f);

        InssService inss = new InssService();
        IrpfService irpf = new IrpfService();

        double descontoInss = inss.calcularInss(salarioTeste);
        double salarioBase = salarioTeste - descontoInss;
        double descontoIrrf = irpf.calcularIrpf(salarioBase);

        System.out.println();
        System.out.println("===== Resumo Formatado =====");
        System.out.printf("Salário Bruto: R$ %.2f%n", salarioTeste);
        System.out.printf("Desconto INSS: R$ %.2f%n", descontoInss);
        System.out.printf("Salário Base: R$ %.2f%n", salarioBase);
        System.out.printf("Desconto IRRF: R$ %.2f%n", descontoIrrf);
    }
}
