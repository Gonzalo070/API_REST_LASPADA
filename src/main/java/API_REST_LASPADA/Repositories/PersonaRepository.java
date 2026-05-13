package API_REST_LASPADA.Repositories;

import API_REST_LASPADA.Entities.Persona;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonaRepository extends BaseRepository<Persona, Long> {
    //Anotacion metodo query
    List<Persona> findByNombreContainingOrApellidoContaining(String nombre, String apellido);

    boolean existsByDni(int dni);

    //Anotacion JPQL parametros indexados
    @Query(value = "SELECT p FROM Persona p WHERE p.nombre LIKE CONCAT('%', ?1, '%') OR p.apellido LIKE CONCAT('%', ?1, '%')")
    List<Persona> search(String filtro);

    //Anotacion JPQL con paginacion
    @Query(value = "SELECT p FROM Persona p WHERE p.nombre LIKE CONCAT('%', :filtro, '%') OR p.apellido LIKE CONCAT('%', :filtro, '%')")
    Page<Persona> search(@Param("filtro") String filtro, Pageable pageable);

    //Anotacion con query nativo
    @Query(
            value = "SELECT * FROM persona WHERE persona.nombre LIKE CONCAT('%', ?1, '%') OR persona.apellido LIKE CONCAT('%', ?1, '%')",
            nativeQuery = true
    )
    List<Persona> searchNativo(String filtro);
}
