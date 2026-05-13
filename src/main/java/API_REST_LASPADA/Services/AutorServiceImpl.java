package API_REST_LASPADA.Services;

import API_REST_LASPADA.Entities.Autor;
import API_REST_LASPADA.Repositories.AutorRepository;
import API_REST_LASPADA.Repositories.BaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AutorServiceImpl extends BaseServiceImpl<Autor, Long> implements AutorService{
    @Autowired
    private AutorRepository autorRepository;

    public AutorServiceImpl(BaseRepository<Autor, Long> baseRepository) {
        super(baseRepository);
    }

}
