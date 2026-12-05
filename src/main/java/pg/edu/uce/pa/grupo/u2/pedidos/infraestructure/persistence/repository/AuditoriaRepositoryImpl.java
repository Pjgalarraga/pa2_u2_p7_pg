package pg.edu.uce.pa.grupo.u2.pedidos.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.model.Auditoria;
import pg.edu.uce.pa.grupo.u2.pedidos.domain.repository.AuditoriaRepository;

@ApplicationScoped 
@Transactional 
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject 
    EntityManager entityManager;



    @Override
    public void create(Auditoria auditoria) {
    
        this.entityManager.persist(auditoria);

    }


}
