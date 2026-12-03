
public class PagoCripto implements ProcesadorPago {

    private double saldoCripto;
    private boolean tokenValido;

    public PagoCripto(double saldoCripto, boolean tokenValido) {
        this.saldoCripto = saldoCripto;
        this.tokenValido = tokenValido;
    }

    @Override
    public boolean efectuarCobro(double monto) {

        System.out.println("\nProcesando pago con criptomonedas...");

        if (monto <= 0 || !tokenValido) {
            System.out.println("Pago rechazado: token invalido.");
            return false;
        }

        if (monto > saldoCripto) {
            System.out.println("Pago rechazado: saldo insuficiente.");
            return false;
        }

        saldoCripto -= monto;

        System.out.println("Validando token...");
        System.out.println("Transaccion aprobada.");
        System.out.println("Saldo restante: $" + saldoCripto);

        return true;
    }
}
