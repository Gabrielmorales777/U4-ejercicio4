
public class PagoTarjetaCredito implements ProcesadorPago {

    private double limiteDisponible;

    public PagoTarjetaCredito(double limiteDisponible) {
        this.limiteDisponible = limiteDisponible;
    }

    @Override
    public boolean efectuarCobro(double monto) {

        System.out.println("\nProcesando pago con tarjeta de credito...");

        if (monto <= 0 || monto > limiteDisponible) {
            System.out.println("Pago rechazado: limite insuficiente.");
            return false;
        }

        limiteDisponible -= monto;

        System.out.println("Validando tarjeta...");
        System.out.println("Transaccion aprobada.");
        System.out.println("Limite restante: $" + limiteDisponible);

        return true;
    }
}
