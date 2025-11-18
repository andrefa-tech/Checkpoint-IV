public class IrpfService {

    public double calcularIrpf(double salarioBase) {
        if (salarioBase <= 1903.98) {
            return 0.0;
        } else if (salarioBase <= 2826.65) {
            return salarioBase * 0.075 - 142.80;
        } else if (salarioBase <= 3751.05) {
            return salarioBase * 0.15 - 354.80;
        } else if (salarioBase <= 4664.68) {
            return salarioBase * 0.225 - 636.13;
        } else {
            return salarioBase * 0.275 - 869.36;
        }
    }
}
