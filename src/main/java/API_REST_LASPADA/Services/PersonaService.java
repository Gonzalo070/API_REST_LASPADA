package API_REST_LASPADA.Services;

import API_REST_LASPADA.Entities.Persona;

import java.util.List;

public interface PersonaService extends BaseService<Persona, Long>{
    List<Persona> search(String filtro)throws Exception;
}
