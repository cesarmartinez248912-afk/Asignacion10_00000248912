package funciones;

import modelo.Paso;
import modelo.Resultado;
import java.util.ArrayList;
import java.util.List;

public class Fibonacci implements FuncionRecursiva {
    private List<Paso> traza;

    @Override
    public Resultado ejecutar(int n) {
        traza = new ArrayList<>();
        int resultado = fibonacci(n, 0, "0");
        return new Resultado(resultado, traza);
    }

    private int fibonacci(int n, int profundidad, String path) {
        // Registrar llamada
        boolean esCasoBase = (n == 0 || n == 1);
        traza.add(new Paso("CALL", "fibonacci", n, profundidad, path, esCasoBase));

        // Caso base
        if (n == 0) {
            traza.add(new Paso("RETURN", n, 0, profundidad, path, null));
            return 0;
        }
        if (n == 1) {
            traza.add(new Paso("RETURN", n, 1, profundidad, path, null));
            return 1;
        }

        // Caso recursivo
        int izq = fibonacci(n - 1, profundidad + 1, path + "L");
        int der = fibonacci(n - 2, profundidad + 1, path + "R");
        int resultado = izq + der;

        traza.add(new Paso("RETURN", n, resultado, profundidad, path, izq + " + " + der));
        return resultado;
    }

    @Override
    public String getNombre() {
        return "Fibonacci";
    }

    @Override
    public String getDescripcion() {
        return "Calcula el n-ésimo número de la serie de Fibonacci";
    }

    @Override
    public String getCodigoFuente() {
        return """
                public static int fibonacci(int n) {
                   // CASO BASE
                   if (n == 0) return 0;
                   if (n == 1) return 1;
                    
                   // CASO RECURSIVO
                   return fibonacci(n - 1) + fibonacci(n - 2);
                }
                """;
    }
}