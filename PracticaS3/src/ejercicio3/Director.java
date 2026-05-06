/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio3;

/**
 *
 * @author vigil
 */
public class Director {
        public void construirReporteContable(ReportePDF.Builder b) {
        b.conEncabezado()
         .conTablaDatos()
         .setAutor("Area Contable");
    }

    public void construirReporteGerencia(ReportePDF.Builder b) {
        b.conEncabezado()
         .conResumenEjecutivo()
         .setAutor("Gerencia");
    }

    public void construirReporteLegal(ReportePDF.Builder b) {
        b.conEncabezado()
         .conFirmaDigital()
         .conPieLegal()
         .setAutor("Area Legal");
    }
}
