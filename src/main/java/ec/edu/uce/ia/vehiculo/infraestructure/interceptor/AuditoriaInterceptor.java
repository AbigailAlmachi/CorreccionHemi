package ec.edu.uce.ia.vehiculo.infraestructure.interceptor;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.edu.uce.ia.vehiculo.domain.model.Auditoria;
import ec.edu.uce.ia.vehiculo.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@Auditar
public class AuditoriaInterceptor {

    @Inject
    private AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object auditar(InvocationContext context)throws Exception{
       
        String nombreMetodo = context.getMethod().getName();
        Long tiempoInicio= System.currentTimeMillis();
        Object resultado = context.proceed();
        Long tiempoFin =System.currentTimeMillis();

        Auditoria auditoria = new Auditoria();
        auditoria.setNombreMetodo(nombreMetodo);
        auditoria.setFechaEjecucion(LocalDateTime.now());
        auditoria.setDuracionEjecucion((int)(tiempoFin-tiempoInicio));
        this.auditoriaRepository.insertar(auditoria);

        return resultado ;

    }

}
