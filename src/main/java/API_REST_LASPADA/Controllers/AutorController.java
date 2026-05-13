package API_REST_LASPADA.Controllers;

import API_REST_LASPADA.Entities.Autor;
import API_REST_LASPADA.Services.AutorServiceImpl;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/autores")
public class AutorController extends BaseControllerImpl<Autor, AutorServiceImpl> {

}
