package modelo;

import java.util.List;

public class Resultado {
    private int valorFinal;
    private List<Paso> traza;

    public Resultado(int valorFinal, List<Paso> traza) {
        this.valorFinal = valorFinal;
        this.traza = traza;
    }

    public int getValorFinal() { return valorFinal; }
    public List<Paso> getTraza() { return traza; }
}