package funciones;

import modelo.Resultado;

public interface FuncionRecursiva {
    Resultado ejecutar(int n);
    String getNombre();
    String getDescripcion();
    String getCodigoFuente();
}