package marcelo.simuladorentregas.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Entrega {
    private String cliente;
    private double distancia;
    private int tempoEstimado;
}
