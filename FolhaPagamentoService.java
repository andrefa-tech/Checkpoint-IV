public class FolhaPagamentoService {

    private InssService inssService;
    private IrpfService irpfService;

    public FolhaPagamentoService() {
        this.inssService = new InssService();
        this.irpfService = new IrpfService();
    }

    public void calcular(Funcionario funcionario) {

        double salarioBruto = funcionario.getSalarioBruto();
        double descontoInss = inssService.calcularInss(salarioBruto);
        double salarioBase = salarioBruto - descontoInss;
        double irrf = irpfService.calcularIrpf(salarioBase);

        System.out.println("==== Cálculo da Folha ====");
        System.out.println("Salário Bruto: " + salarioBruto);
        System.out.println("Desconto INSS: " + descontoInss);
        System.out.println("Salário Base IRRF: " + salarioBase);
        System.out.println("Desconto IRRF: " + irrf);
    }
}
