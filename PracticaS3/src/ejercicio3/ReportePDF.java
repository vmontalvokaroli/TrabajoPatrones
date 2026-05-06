/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author Sala 8
 */
public class ReportePDF {
     private String titulo;
    private boolean encabezado;
    private boolean tablaDatos;
    private boolean resumenEjecutivo;
    private boolean firmaDigital;
    private boolean pieLegal;
    private String autor;


    
    private ReportePDF(Builder builder) {
        this.titulo = builder.titulo;
        this.encabezado = builder.encabezado;
        this.tablaDatos = builder.tablaDatos;
        this.resumenEjecutivo = builder.resumenEjecutivo;
        this.firmaDigital = builder.firmaDigital;
        this.pieLegal = builder.pieLegal;
        this.autor = builder.autor;
    }
    
    public void mostrar() {
        System.out.println("------REPORTE PDF ------");
        System.out.println("Titulo: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Encabezado: " + encabezado);
        System.out.println("Tabla de Datos: " + tablaDatos);
        System.out.println("Resumen Ejecutivo: " + resumenEjecutivo);
        System.out.println("Firma Digital: " + firmaDigital);
        System.out.println("Pie Legal: " + pieLegal);
        System.out.println();
    }

    // BUILDER
    public static class Builder {
        private String titulo;
        private boolean encabezado;
        private boolean tablaDatos;
        private boolean resumenEjecutivo;
        private boolean firmaDigital;
        private boolean pieLegal;
        private String autor;

        public Builder(String titulo) {
            this.titulo = titulo;
        }

        public Builder conEncabezado() {
            this.encabezado = true;
            return this;
        }

        public Builder conTablaDatos() {
            this.tablaDatos = true;
            return this;
        }

        public Builder conResumenEjecutivo() {
            this.resumenEjecutivo = true;
            return this;
        }

        public Builder conFirmaDigital() {
            this.firmaDigital = true;
            return this;
        }

        public Builder conPieLegal() {
            this.pieLegal = true;
            return this;
        }

        public Builder setAutor(String autor) {
            this.autor = autor;
            return this;
        }

        public ReportePDF build() {
            return new ReportePDF(this);
        }
    }
}
