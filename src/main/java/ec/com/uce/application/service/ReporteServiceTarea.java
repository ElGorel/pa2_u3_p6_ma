package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;


public class ReporteServiceTarea implements Runnable{

    
    private ReporteService reporteService;

    private Reporte Reporte;


    public ReporteServiceTarea ( Reporte reporte,ReporteService reporteService){
        this.Reporte=reporte;
        this.reporteService=reporteService;
    }






    @Override
    public void run() {
        System.out.println("guardando reporte desde el hilo: " + Thread.currentThread().getName());
        this.reporteService.guardarReporte(this.Reporte);
    }

}
