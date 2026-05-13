package API_REST_LASPADA.Controllers;

import API_REST_LASPADA.Entities.Localidad;
import API_REST_LASPADA.Services.LocalidadServiceImpl;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping(path = "api/v1/localidades")
public class LocalidadController extends BaseControllerImpl<Localidad, LocalidadServiceImpl> {

}
