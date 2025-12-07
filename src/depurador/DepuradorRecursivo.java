package depurador;

import modelo.Paso;
import modelo.Resultado;
import funciones.FuncionRecursiva;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class DepuradorRecursivo {

    public void ejecutarYMostrar(FuncionRecursiva funcion, int n) {
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("  DEPURACIÓN MANUAL DE RECURSIÓN - ITSON");
        System.out.println("═══════════════════════════════════════════════════════\n");

        System.out.println("Función: " + funcion.getNombre());
        System.out.println("Descripción: " + funcion.getDescripcion());
        System.out.println("\n--- CÓDIGO FUENTE ---");
        System.out.println(funcion.getCodigoFuente());

        System.out.println("\n--- EJECUTANDO: " + funcion.getNombre() + "(" + n + ") ---\n");

        Resultado resultado = funcion.ejecutar(n);

        mostrarTraza(resultado.getTraza());
        mostrarArbol(resultado.getTraza());
        mostrarPila(resultado.getTraza());

        System.out.println("  RESULTADO FINAL: " + resultado.getValorFinal() + "                       ║");

    }

    private void mostrarTraza(List<Paso> traza) {

        System.out.println("  TRAZA DE EJECUCIÓN PASO A PASO");
        System.out.println("\n");

        int numPaso = 1;
        for (Paso paso : traza) {
            System.out.printf("Paso %2d: %s\n", numPaso++, paso);
        }
        System.out.println();
    }

    private void mostrarArbol(List<Paso> traza) {

        System.out.println("  ÁRBOL DE RECURSIÓN");
        System.out.println("\n");

        for (Paso paso : traza) {
            if (paso.getTipo().equals("CALL")) {
                String indent = "    ".repeat(paso.getProfundidad());
                String marcador = paso.isEsCasoBase() ? " ⬤ CASO BASE" : "";
                System.out.printf("%s├─ %s(%d)%s\n",
                        indent,
                        paso.getFuncion(),
                        paso.getParametro(),
                        marcador);
            }
        }
        System.out.println();
    }

    private void mostrarPila(List<Paso> traza) {

        System.out.println("  PILA DE EJECUCIÓN (CALL STACK)");
        System.out.println("\n");

        Stack<Paso> pila = new Stack<>();
        int profundidadMaxima = 0;

        System.out.println("Momentos clave de la pila:\n");

        for (int i = 0; i < traza.size(); i++) {
            Paso paso = traza.get(i);

            if (paso.getTipo().equals("CALL")) {
                pila.push(paso);
                if (pila.size() > profundidadMaxima) {
                    profundidadMaxima = pila.size();
                    System.out.println("MOMENTO " + profundidadMaxima + ": Máxima profundidad alcanzada");
                    mostrarEstadoPila(new ArrayList<>(pila));
                }
            } else if (paso.getTipo().equals("RETURN")) {
                // Buscar y remover el paso correspondiente
                for (int j = pila.size() - 1; j >= 0; j--) {
                    if (pila.get(j).getPath().equals(paso.getPath())) {
                        pila.remove(j);
                        break;
                    }
                }
            }
        }

        System.out.println("\nMOMENTO FINAL: Pila vacía");

        System.out.println(" [VACÍA]");

        System.out.println();
    }

    private void mostrarEstadoPila(List<Paso> pila) {
        System.out.println("┌─────────────────────┐");
        for (int i = pila.size() - 1; i >= 0; i--) {
            Paso p = pila.get(i);
            String marcador = (i == pila.size() - 1) ? " ← TOPE" : (i == 0) ? " ← BASE" : "";
            System.out.printf("│ %s(%d)%s%s │\n",
                    p.getFuncion(),
                    p.getParametro(),
                    " ".repeat(Math.max(1, 8 - p.getFuncion().length() - String.valueOf(p.getParametro()).length())),
                    marcador);
        }
        System.out.println("└─────────────────────┘\n");
    }
}