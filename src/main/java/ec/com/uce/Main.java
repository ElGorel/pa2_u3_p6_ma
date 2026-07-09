package ec.com.uce;

import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Reporte;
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
       private ReporteService reporteService;
       
        @Override
        public int run(String... args){

            List<Reporte> lista = new ArrayList<>();

           for(int i = 0;i<10;i++){

            Reporte r1 = new Reporte();
            r1.setNombre("reporte");
            r1.setTexto("reporte creado por el for");
            lista.add(r1);


           }

            


            this.reporteService.guardarListaReportes(lista);



            return 0;
        }
    }

}
