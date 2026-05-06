/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author Sala 8
 */
public class Main {
    public static void main(String[] args) {
        // Tres referencias simulado con variables separadas
        DatabaseConnection ref1 = DatabaseConnection.getInstance();
        DatabaseConnection ref2 = DatabaseConnection.getInstance();
        DatabaseConnection ref3 = DatabaseConnection.getInstance();

        // Imprime hashCode de cada una
        System.out.println("hashCode ref1: " + ref1.hashCode());
        System.out.println("hashCode ref2: " + ref2.hashCode());
        System.out.println("hashCode ref3: " + ref3.hashCode());

        // Verificar que son la misma instancia
        if (ref1 == ref2 && ref2 == ref3) {
            System.out.println("Todas apuntan a la misma instancia");
        } else {
            System.out.println("Son instancias diferentes");
        }
    }
}

