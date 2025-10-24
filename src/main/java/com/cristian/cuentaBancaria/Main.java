package com.cristian.cuentaBancaria;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
 * Autor: Cristian Arias
 * Fecha: 23/10/2025 Version: 1.0
 * Descripción: Programa principal que permite al usuario seleccionar
 * el tipo de cuenta bancaria (Ahorro o Corriente), ingresar datos,
 * realizar depósitos, retiros y mostrar el extracto mensual.
 */

public class Main {

    public static void main(String[] args) throws IOException {
        // Se usa BufferedReader para leer datos ingresados por el usuario desde la consola
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // --- Interfaz inicial del sistema ---
        System.out.println("==================================");
        System.out.println("    SISTEMA DE CUENTA BANCARIA CRISTIAN ARIAS   ");
        System.out.println("==================================");
        System.out.println("Seleccione el tipo de cuenta:");
        System.out.println("1.- Cuenta de Ahorro");
        System.out.println("2.- Cuenta Corriente");
        System.out.print("Opción: ");

        // Se lee la opción seleccionada (1 o 2)
        int opcion = Integer.parseInt(br.readLine());

        // Declaración de variables para almacenar los datos de entrada
        float saldo, tasaAnual, cantidadDepositar, cantidadRetirar;

        // --- Solicitar datos básicos de la cuenta ---
        System.out.print("\nIngrese el saldo inicial: ");
        saldo = Float.parseFloat(br.readLine()); // lee el saldo inicial ingresado por el usuario

        System.out.print("Ingrese la tasa anual: ");
        tasaAnual = Float.parseFloat(br.readLine()); // lee la tasa de interés anual

        // --- Opción 1: Cuenta de Ahorro ---
        if (opcion == 1) {
            // Se crea una instancia (objeto) de la clase CuentaAhorro
            CuentaAhorro cuentaAhorro = new CuentaAhorro(saldo, tasaAnual);

            // Solicita una cantidad para depositar
            System.out.print("Ingrese la cantidad a depositar: ");
            cantidadDepositar = Float.parseFloat(br.readLine());
            cuentaAhorro.depositar(cantidadDepositar); // llama al metodo depositar()

            // Solicita una cantidad para retirar
            System.out.print("Ingrese la cantidad a retirar: ");
            cantidadRetirar = Float.parseFloat(br.readLine());
            cuentaAhorro.retirar(cantidadRetirar); // llama al metodo retirar()

            // Genera el extracto mensual (resta comisión y calcula intereses)
            cuentaAhorro.extractoMensual();

            // Muestra en consola la información actualizada de la cuenta
            cuentaAhorro.imprimir();
        }

        // --- Opción 2: Cuenta Corriente ---
        else if (opcion == 2) {
            // Se crea una instancia (objeto) de la clase CuentaCorriente
            CuentaCorriente cuentaCorriente = new CuentaCorriente(saldo, tasaAnual);

            // Solicita una cantidad para depositar
            System.out.print("Ingrese la cantidad a depositar: ");
            cantidadDepositar = Float.parseFloat(br.readLine());
            cuentaCorriente.depositar(cantidadDepositar); // realiza depósito

            // Solicita una cantidad para retirar
            System.out.print("Ingrese la cantidad a retirar: ");
            cantidadRetirar = Float.parseFloat(br.readLine());
            cuentaCorriente.retirar(cantidadRetirar); // realiza retiro (usa método heredado)

            // Genera el extracto mensual (aplica comisión e interés si corresponde)
            cuentaCorriente.extractoMensual();

            // Muestra la información actualizada de la cuenta corriente
            cuentaCorriente.imprimir();
        }

        // --- Opción inválida ---
        else {
            System.out.println("Opción no válida. Intente nuevamente.");
        }

        // --- Mensaje final ---
        System.out.println("\nGracias por usar el sistema bancario de Cristian.");
    }
}
