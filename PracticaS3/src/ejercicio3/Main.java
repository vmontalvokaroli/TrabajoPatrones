/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author Sala 8
 */
public class Main {

    public static void main(String[] args) {

        Director director = new Director();

        // Reporte Contable
        ReportePDF.Builder builder1 = new ReportePDF.Builder("Reporte Contable");
        director.construirReporteContable(builder1);
        ReportePDF r1 = builder1.build();
        r1.mostrar();

        // Reporte Gerencia
        ReportePDF.Builder builder2 = new ReportePDF.Builder("Reporte Gerencia");
        director.construirReporteGerencia(builder2);
        ReportePDF r2 = builder2.build();
        r2.mostrar();

        // Reporte Legal
        ReportePDF.Builder builder3 = new ReportePDF.Builder("Reporte Legal");
        director.construirReporteLegal(builder3);
        ReportePDF r3 = builder3.build();
        r3.mostrar();
    }
}
