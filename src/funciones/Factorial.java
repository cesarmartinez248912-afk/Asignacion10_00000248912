package funciones;

import modelo.Paso;
import modelo.Resultado;
import java.util.ArrayList;
import java.util.List;

public class Factorial implements FuncionRecursiva {
    private List<Paso> traza;

    @Override
    public Resultado ejecutar(int n) {
        traza = new ArrayList<>();
        int resultado = factorial(n, 0, "0");
        return new Resultado(resultado, traza);
    }

    private int factorial(int n, int profundidad, String path) {
        boolean esCasoBase = (n == 0 || n == 1);
        traza.add(new Paso("CALL", "factorial", n, profundidad, path, esCasoBase));

        if (n == 0 || n == 1) {
            traza.add(new Paso("RETURN", n, 1, profundidad, path, null));
            return 1;
        }

        int subResultado = factorial(n - 1, profundidad + 1, path + "C");
        int resultado = n * subResultado;

        traza.add(new Paso("RETURN", n, resultado, profundidad, path, n + " × " + subResultado));
        return resultado;
    }

    @Override
    public String getNombre() {
        return "Factorial";
    }

    @Override
    public String getDescripcion() {
        return "Calcula el factorial de n (n!)";
    }

    @Override
    public String getCodigoFuente() {
        return """
                public static int factorial(int n) {
                    // CASO BASE
                    if (n == 0 || n == 1) return 1;
                    
                    // CASO RECURSIVO
                    return n * factorial(n - 1);
                }
                """;
    }
}