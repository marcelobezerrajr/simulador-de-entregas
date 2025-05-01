package marcelo.simuladorentregas.dto;

import lombok.Getter;
import lombok.Setter;
import marcelo.simuladorentregas.model.TransporteTipo;

@Getter
@Setter
public class EntregaRequest {
    private String cliente;
    private double[] origem;
    private double[] destino;
    private TransporteTipo transporte;
}
