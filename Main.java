
public class Main {

    public static void main(String[] args) {

        CarritoCompras carrito = new CarritoCompras();

        // Creamos las diferentes pasarelas
        ProcesadorPago tarjeta = new PagoTarjetaCredito(100000);

        ProcesadorPago cripto = new PagoCripto(80000, true);

        ProcesadorPago billetera = new PagoBilleteraDigital(50000);

        // Compra utilizando tarjeta de credito
        carrito.finalizarCompra(tarjeta, 30000);

        // Compra utilizando criptomonedas
        carrito.finalizarCompra(cripto, 60000);

        // Compra utilizando billetera digital
        carrito.finalizarCompra(billetera, 20000);

        // Intentamos una compra con saldo insuficiente
        carrito.finalizarCompra(billetera, 40000);

    }
}
