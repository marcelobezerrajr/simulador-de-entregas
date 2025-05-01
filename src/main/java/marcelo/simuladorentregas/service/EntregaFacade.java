package marcelo.simuladorentregas.service;

import marcelo.simuladorentregas.api.ORSClient;
import marcelo.simuladorentregas.model.Entrega;
import marcelo.simuladorentregas.strategy.CalculoTempoStrategy;

public class EntregaFacade {
    public void processarEntrega(String cliente, double[] origem, double[] destino, CalculoTempoStrategy estrategia) {
        try {
            double distancia = ORSClient.getDistanceKM(origem, destino);
            int tempoEstimado = estrategia.calcularTempoEstimado(distancia);
            Entrega entrega = new Entrega(cliente, distancia, tempoEstimado);
            CentralDeEntregas.getInstancia().registrarEntrega(entrega);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao calcular entrega: " + e.getMessage());
        }
    }
}

