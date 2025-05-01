package marcelo.simuladorentregas.strategy;

public class EntregaCarro implements CalculoTempoStrategy {
    public int calcularTempoEstimado(double distanciaKM) {
        return (int) (distanciaKM * 5);
    }
}
