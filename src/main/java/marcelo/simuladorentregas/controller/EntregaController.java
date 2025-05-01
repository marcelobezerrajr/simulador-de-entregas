package marcelo.simuladorentregas.controller;

import marcelo.simuladorentregas.dto.EntregaRequest;
import marcelo.simuladorentregas.model.Entrega;
import marcelo.simuladorentregas.service.CentralDeEntregas;
import marcelo.simuladorentregas.service.EntregaFacade;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entregas")
public class EntregaController {

    private final EntregaFacade entregaFacade = new EntregaFacade();

    @GetMapping
    public List<Entrega> listarEntregas() {
        return CentralDeEntregas.getInstancia().listarEntregas();
    }

    @PostMapping
    public String criarEntrega(@RequestBody EntregaRequest request) {
        entregaFacade.processarEntrega(
                request.getCliente(),
                request.getOrigem(),
                request.getDestino(),
                request.getTransporte().getEstrategia()
        );
        return "Entrega registrada com sucesso!";
    }
}
