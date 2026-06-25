package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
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
       private FacturaService facturaService;
       
        @Override
        public int run(String... args){
            
            System.out.println("prueba proyecto nuevo");
            
            Factura f = new Factura();
            f.setFecha(LocalDate.of(2026, 10, 1));
            f.setNumero("0001-001");
            f.setRuc("1805223045001");

            Factura f2 = new Factura();
            f.setFecha(LocalDate.of(2026, 11, 1));
            f.setNumero("0001-002");
            f.setRuc("1805223045001");




            this.facturaService.guardar(f2);

            Factura f1=this.facturaService.buscarPorId(1);
            System.out.println(f1.getNumero());





            return 0;
        }
    }

}
