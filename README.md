# U4-ejercicio4
# Pasarelas de Pago y Procesamiento Dinámico de Transacciones

## Objetivo principal del ejercicio

Desarrollar un sistema de procesamiento de pagos en Java aplicando interfaces, implementación de contratos y polimorfismo.

## Descripción

El sistema permite procesar compras mediante tres métodos de pago:

- **PagoTarjetaCredito:** verifica el límite disponible de la tarjeta.
- **PagoCripto:** valida un token y comprueba el saldo en criptomonedas.
- **PagoBilleteraDigital:** verifica el saldo disponible en la billetera virtual.

La interfaz `ProcesadorPago` establece el método común `efectuarCobro()`.

La clase `CarritoCompras` permite finalizar compras utilizando cualquier pasarela de pago sin depender de su implementación interna.

## Conceptos aplicados

- Interfaces.
- Implementación de interfaces (`implements`).
- Sobrescritura de métodos (`@Override`).
- Polimorfismo.
- Encapsulamiento.
- Validaciones condicionales.
- Retorno de valores booleanos.

## Resultado

El programa simula transacciones con diferentes métodos de pago, valida las condiciones de cada pasarela y muestra si las compras fueron aprobadas o rechazadas.

**Nota:** Los pagos, saldos y validaciones son simulados. No se realizan transacciones monetarias reales.

![U4 ejercicio4](U4%20ejercicio4.png)
