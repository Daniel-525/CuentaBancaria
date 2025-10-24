package com.cristian.cuentaBancaria;
/*
 *author: Cristian Arias
 * Fecha y version: 23/10/2025 Version:1.0
 * Descripcion: Implementamos una clase cuenta que va
 * a tener los siguientes atributos: saldo tipo flotante
 * se inicia en 0, numero de consignaciones tipo entero,
 * numero de restiros tipo entero, tasa anual tipo flotante
 */

public class Cuenta {
    //Atributo Saldo
    protected float saldo;
    //Atributo numero deposito
    protected int numeroDepositos = 0;
    //Atributo numero de Retiros
    protected int numeroRetiro = 0;
    //Atributo tasa anual
    protected float tasaAnual;
    //Atributo comision Mensual
    protected float comisionMensual = 0;
    /*
     * Constructor de la clase Cuenta
     * @param saldo parametro que define el saldo de la cuenta
     * @param tasaAnual parametro que define la tasa anual de interes de la cuenta
     */
    public  Cuenta(float saldo, float tasaAnual) {
        this.saldo = saldo;
        this.tasaAnual = tasaAnual;
    }
    /*
     * El metodo despositar recibe una cantidad a depositar y actualiza el saldo
     * @param cantidad que deposita el usuario
     */
    public void depositar (float cantidad){
        //Actualizar el saldo
        saldo = saldo + cantidad;
        //Actualizo el umero de depositos
        numeroDepositos = numeroDepositos + 1;
    }
    /*
     * El metodo
     * @param cantidad
     */
    public void retirar (float cantidad){
        //Actualizo el saldo
        float nuevoSaldo = saldo - cantidad;
        //Hago una condicion para verificar el saldo de la cuenta
        if (nuevoSaldo >= 0) {
            //Actualizo el saldo
            saldo = saldo - cantidad;
            //Sumamos el numero de retiro
            numeroRetiro = numeroRetiro + 1;
        }
        else {
            System.out.println("El monto a retirar es mayor al saldo actual");
        }
    }
    /*
     * Calcular el interes mensual de la cuenta y actualizar el saldo correspondiente
     * @pamram saldo del interes mensual
     */

    public void calcularInteres(){
        //Tasa mensual
        float tasaMesual = tasaAnual / 12;
        //Interes Mensual
        float interesMensual = saldo * (tasaMesual * 12);
        // Actualizamos el saldo
        saldo = saldo + interesMensual;
    }
    /*
     * Metodo para generar el extracto mensual
     */
    public void extractoMensual(){
        saldo = saldo - comisionMensual;
        calcularInteres();
    }
}