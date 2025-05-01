package marcelo.simuladorentregas.strategy;

public class EntregaBike implements CalculoTempoStrategy {
    public int calcularTempoEstimado(double distanciaKM) {
        return (int) (distanciaKM * 8);
    }
}
