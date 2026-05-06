/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 *
 * @author Sala 8
 */
public class Logger {
    private static Logger instancia;
    private final List<String> historial;
    
    // Constructor privado
    private Logger() {  
        this.historial = new java.util.ArrayList<>();
    }

    public static Logger getInstance() {
        if (instancia == null) {
            instancia = new Logger();
        }
        return instancia;
    }

    public void registrar(String nivel, String mensaje) {
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String entrada = "[" + nivel.toUpperCase() + "] " + ahora.format(formato) + " - " + mensaje;
        historial.add(entrada);
    }

    public void imprimirHistorial() {
        System.out.println("--- HISTORIAL DE AUDITORÍA ---");
        for (String registro : historial) {
            System.out.println(registro);
        }
    }
}
