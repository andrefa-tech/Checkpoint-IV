public class InssService {

    public double calcularInss(double salario) {
        if (salario <= 1212.00) {
            return salario * 0.075; // 7,5%
        } else if (salario <= 2427.35) {
            return salario * 0.09; // 9%
        } else if (salario <= 3641.03) {
            return salario * 0.12; // 12%
        } else if (salario <= 7087.22) {
            return salario * 0.14; // 14%
        } else {
            return 828.39; // Teto do INSS
        }
    }
}
