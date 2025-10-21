package eci.edu.dosw.taller.TallerCI.CD.repository;

import eci.edu.dosw.taller.TallerCI.CD.model.Receta;
import eci.edu.dosw.taller.TallerCI.CD.model.TipoAutor;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RecetaRepository extends MongoRepository<Receta, String> {
    List<Receta> findByTipoAutor(TipoAutor tipoAutor);
    List<Receta> findByTemporada(Integer temporada);
}
