package marcelo.simuladorentregas.service;

import marcelo.simuladorentregas.model.Entrega;

import java.util.ArrayList;
import java.util.List;

public class CentralDeEntregas {
    private static CentralDeEntregas instancia;
    private List<Entrega> entregas = new ArrayList<>();

    private CentralDeEntregas() {
    }

    public static CentralDeEntregas getInstancia() {
        if (instancia == null) instancia = new CentralDeEntregas();
        return instancia;
    }

    public void registrarEntrega(Entrega e) {
        entregas.add(e);
    }

    public List<Entrega> listarEntregas() {
        return entregas;
    }
}

