package com.cristian.cuentaBancaria;
/*
* Author: Cristian Arias
* Fecha: 23/10/2025
* Descripcion: Esta clase denominada CuentaCorriente modela una cuenta bancaria que es una
* subclase de Cuenta. Tiene un nuevo atributo : Sobregiro
*/

public class CuentaCorriente extends Cuenta {
    float sobregiro;
    /*
    * Constructor de la clase CuentaCorriente
    * @param saldo Parametro que define el saldo de la cuenta corriente
    * @param tasa parametro que define la tasa anual del interes de la cuenta corriente
     */
    public CuentaCorriente(float saldo, float tasa) {
        super(saldo, tasa);
        sobregiro = 0;
    }
    public void retirar(float cantidad) {
        float resultado = saldo - cantidad;
        if (resultado <= 0) {
            sobregiro = sobregiro - resultado;
            saldo = 0;
        }else{
            super.retirar(cantidad);
        }
    }

    public void depositar(float cantidad) {
        float residuo = sobregiro - cantidad;
        // Si existe un sobregiro pendiente
        if (sobregiro > 0){
            if (residuo > 0){
                // Caso 1: el depósito NO alcanza para cubrirtodo el sobregiro
                // Se reduce el sobregiro, pero el saldo sigue en 0
                sobregiro = 0;
                saldo = residuo;
            }else{
                sobregiro = -residuo;
                saldo = 0;
            }
        }else{
            super.depositar(cantidad);
        }
    }
    /*
     * Metodo para mostrar la información de la cuenta corriente
     * Muestra el saldo, la comisión mensual, el número total de transacciones
     * y el valor actual del sobregiro (si existe).
     */
    public void imprimir(){
        System.out.println("Saldo: $ " + saldo);
        System.out.println("Cargo Mensual: $ " + comisionMensual);
        System.out.println("Numero de transacciones : " + (numeroDepositos + numeroRetiro));
        System.out.println("Valor de sobregiro = $ " + sobregiro);
        System.out.println();
    }
}
