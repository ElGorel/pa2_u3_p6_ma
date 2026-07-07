package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.domain.model.Factura;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {


public static void main(String... args){

    Quarkus.run(App.class,args);


}

    public static class App implements QuarkusApplication{
       
        @Inject
       private FacturaServiceCompletableFuture facturaService;
       
        @Override
        public int run(String... args){

            String nombrehilo = Thread.currentThread().getName();

            System.out.println("nombre del hilo main  " + nombrehilo);
            System.out.println("ID: "+ Thread.currentThread().threadId());

            
            System.out.println("prueba proyecto nuevo");
            
            Factura f = new Factura();
            f.setFecha(LocalDate.of(2026, 10, 1));
            f.setNumero("0001-004");
            f.setRuc("1485223045001");

            Factura f2 = new Factura();
            f.setFecha(LocalDate.of(2026, 11, 1));
            f.setNumero("0001-006");
            f.setRuc("1805245845001");




            this.facturaService.guardar(f2);






            return 0;
        }
    }

}
