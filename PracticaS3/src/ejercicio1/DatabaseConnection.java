/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author Sala 8
 */
public class DatabaseConnection {

    private static volatile DatabaseConnection uniqueInstance;

    private String url;

    // Constructor privado
    private DatabaseConnection() {
        // Simulación de la configuración de la conexión
        this.url = "conexion_simulada";
        System.out.println("Creando la conexión a la base de datos...");
    }

    // Método getInstance() con doble verificación (double-checked locking)
    public static DatabaseConnection getInstance() {
        if (uniqueInstance == null) {
            synchronized (DatabaseConnection.class) {
                if (uniqueInstance == null) {
                    uniqueInstance = new DatabaseConnection();
                }
            }
        }
        return uniqueInstance;
    }

    // Simula la ejecución de una consulta SQL
    public void ejecutarConsulta(String sql) {
        System.out.println("ID Instancia: " + this.hashCode());
        System.out.println("Conectado a: " + this.url);
        System.out.println("Ejecutando SQL: " + sql);
    }
}
