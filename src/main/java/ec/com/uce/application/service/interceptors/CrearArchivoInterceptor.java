package ec.com.uce.application.service.interceptors;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@CrearArchivo
@Priority(Interceptor.Priority.APPLICATION)
public class CrearArchivoInterceptor {

    private final Path rutaArchivo = Paths.get("registro_estudiantes.txt");

    @AroundInvoke
    public Object interceptar(InvocationContext context) throws Exception {
        // 1. Proceder con la ejecución del método original (crear el estudiante)
        Object resultado = context.proceed();

        // 2. Si el método terminó con éxito, ejecutamos nuestra lógica de archivo
        String nombreMetodo = context.getMethod().getName();
        
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String fechaActual = ahora.format(formato);

        String lineaRegistro = String.format("[%s] Interceptor Quarkus -> Método: %s - Estudiante procesado.\n", fechaActual, nombreMetodo);

        try {
            if (!Files.exists(rutaArchivo)) {
                Files.createFile(rutaArchivo);
            }
            Files.writeString(rutaArchivo, lineaRegistro, StandardOpenOption.APPEND);
        } catch (IOException e) {
            // Nota: En Quarkus es mejor usar un Logger, pero System.err funciona para este ejemplo
            System.err.println("Error al escribir bitácora: " + e.getMessage());
        }

        // 3. Retornar el resultado del método original
        return resultado;
    }




}
