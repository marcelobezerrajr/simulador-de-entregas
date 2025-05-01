package marcelo.simuladorentregas.strategy;

public class EntregaMoto implements CalculoTempoStrategy {
    public int calcularTempoEstimado(double distanciaKM) {
        return (int) (distanciaKM * 4);
    }
}
