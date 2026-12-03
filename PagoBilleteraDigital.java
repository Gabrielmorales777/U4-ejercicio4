
public class PagoBilleteraDigital implements ProcesadorPago {

    private double saldoDisponible;

    public PagoBilleteraDigital(double saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }

    @Override
    public boolean efectuarCobro(double monto) {

        System.out.println("\nProcesando pago con billetera digital...");

        if (monto <= 0 || monto > saldoDisponible) {
            System.out.println("Pago rechazado: saldo insuficiente.");
            return false;
        }

        saldoDisponible -= monto;

        System.out.println("Verificando cuenta...");
        System.out.println("Transaccion aprobada.");
        System.out.println("Saldo restante: $" + saldoDisponible);

        return true;
    }
}
