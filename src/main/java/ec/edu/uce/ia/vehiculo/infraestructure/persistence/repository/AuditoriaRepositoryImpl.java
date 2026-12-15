package ec.edu.uce.ia.vehiculo.infraestructure.persistence.repository;

import ec.edu.uce.ia.vehiculo.domain.model.Auditoria;
import ec.edu.uce.ia.vehiculo.domain.repository.AuditoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

@ApplicationScoped
public class AuditoriaRepositoryImpl implements AuditoriaRepository{

    @Inject
    private EntityManager entityManager;
    @Override
    public void insertar(Auditoria auditoria) {
    this.entityManager.persist(auditoria); 
    }

}
