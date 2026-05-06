/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

/**
 *
 * @author Sala 8
 */
public class Main {
    public static void main(String[] args) {
        
        // Módulo 1: Login
        Logger moduloLogin = Logger.getInstance();
        moduloLogin.registrar("INFO", "Usuario 'Carlos' inició sesion.");

        // Módulo 2: Transferencia
        Logger moduloTransferencia = Logger.getInstance();
        moduloTransferencia.registrar("INFO", "Transferencia de 200 a Cuenta 12345.");

        // Módulo 3: Retiro
        Logger moduloRetiro = Logger.getInstance();
        moduloRetiro.registrar("WARN", "Retiro de 50 en Cajero Automatico.");

        // Imprimir el historial completo al final
        moduloRetiro.imprimirHistorial();
    }
}
