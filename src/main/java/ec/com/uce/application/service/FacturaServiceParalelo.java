package ec.com.uce.application.service;

import org.eclipse.microprofile.context.ManagedExecutor;

import ec.com.uce.application.service.interceptors.MedirTiempo;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infrastructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional; // <- IMPORTANTE

@ApplicationScoped
@Transactional
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private MailService mailService; // Inyectamos aquí para mantener el Proxy del interceptor

    @Inject
    private ReporteService reporteService; // Asegúrate de tener este servicio inyectado

    @Inject
    private ManagedExecutor managedExecutor; // El pool de hilos administrado por Quarkus

    @MedirTiempo
    public void guardar(Factura factura) {
        
        String nombrehiloFacturaS = Thread.currentThread().getName();
        System.out.println("nombre del hilo FacturaS: " + nombrehiloFacturaS + " (ID: " + Thread.currentThread().threadId() + ")");

        // 1. Guardar factura en el hilo principal
        this.facturaRepositoryImpl.persist(factura);

        // 2. Ejecutar Reporte en un hilo del pool de Quarkus
        Reporte repo = new Reporte();
        ReporteServiceTarea reporteTarea = new ReporteServiceTarea(repo,reporteService);
        managedExecutor.submit(reporteTarea);

        // 3. Ejecutar Mail en otro hilo del pool de Quarkus
        Mail mail = new Mail();
        MailServiceTarea mailtTarea = new MailServiceTarea(mail,mailService);
        managedExecutor.submit(mailtTarea);

        


    }
}