package funciones;

import modelo.Paso;
import modelo.Resultado;
import java.util.ArrayList;
import java.util.List;

public class SumaN implements FuncionRecursiva {
    private List<Paso> traza;

    @Override
    public Resultado ejecutar(int n) {
        traza = new ArrayList<>();
        int resultado = sumaN(n, 0, "0");
        return new Resultado(resultado, traza);
    }

    private int sumaN(int n, int profundidad, String path) {
        boolean esCasoBase = (n == 0);
        traza.add(new Paso("CALL", "sumaN", n, profundidad, path, esCasoBase));

        if (n == 0) {
            traza.add(new Paso("RETURN", n, 0, profundidad, path, null));
            return 0;
        }

        int subResultado = sumaN(n - 1, profundidad + 1, path + "C");
        int resultado = n + subResultado;

        traza.add(new Paso("RETURN", n, resultado, profundidad, path, n + " + " + subResultado));
        return resultado;
    }

    @Override
    public String getNombre() {
        return "Suma 1 hasta N";
    }

    @Override
    public String getDescripcion() {
        return "Calcula la suma de 1 + 2 + 3 + ... + n";
    }

    @Override
    public String getCodigoFuente() {
        return """
                public static int sumaN(int n) {
                    // CASO BASE
                    if (n == 0) return 0;
                    
                    // CASO RECURSIVO
                    return n + sumaN(n - 1);
                }
                """;
    }
}