package marcelo.simuladorentregas.model;

import marcelo.simuladorentregas.strategy.CalculoTempoStrategy;
import marcelo.simuladorentregas.strategy.EntregaBike;
import marcelo.simuladorentregas.strategy.EntregaCarro;
import marcelo.simuladorentregas.strategy.EntregaMoto;

public enum TransporteTipo {
    BIKE(new EntregaBike()),
    MOTO(new EntregaMoto()),
    CARRO(new EntregaCarro());

    private final CalculoTempoStrategy estrategia;

    TransporteTipo(CalculoTempoStrategy estrategia) {
        this.estrategia = estrategia;
    }

    public CalculoTempoStrategy getEstrategia() {
        return estrategia;
    }
}

