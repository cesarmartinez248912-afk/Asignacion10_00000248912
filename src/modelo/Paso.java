package modelo;

public class Paso {
    private String tipo; // "CALL" o "RETURN"
    private String funcion;
    private int parametro;
    private Integer resultado;
    private int profundidad;
    private String path;
    private boolean esCasoBase;
    private String calculo;

    public Paso(String tipo, String funcion, int parametro, int profundidad, String path, boolean esCasoBase) {
        this.tipo = tipo;
        this.funcion = funcion;
        this.parametro = parametro;
        this.profundidad = profundidad;
        this.path = path;
        this.esCasoBase = esCasoBase;
    }

    // Constructor para retornos
    public Paso(String tipo, int parametro, int resultado, int profundidad, String path, String calculo) {
        this.tipo = tipo;
        this.parametro = parametro;
        this.resultado = resultado;
        this.profundidad = profundidad;
        this.path = path;
        this.calculo = calculo;
    }


    public String getTipo() { return tipo; }
    public String getFuncion() { return funcion; }
    public int getParametro() { return parametro; }
    public Integer getResultado() { return resultado; }
    public int getProfundidad() { return profundidad; }
    public String getPath() { return path; }
    public boolean isEsCasoBase() { return esCasoBase; }
    public String getCalculo() { return calculo; }

    @Override
    public String toString() {
        if (tipo.equals("CALL")) {
            return String.format("%s%s(%d) %s",
                    "  ".repeat(profundidad),
                    funcion,
                    parametro,
                    esCasoBase ? "← CASO BASE" : "");
        } else {
            return String.format("%sretorna %d%s",
                    "  ".repeat(profundidad),
                    resultado,
                    calculo != null ? " [" + calculo + "]" : "");
        }
    }
}