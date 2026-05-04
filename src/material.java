
public abstract class material implements catalogable{

    private String codigo;
    private String titulo;
    private int    anio;
    private boolean disponible;

    public material(String codigo, String titulo, int anio) {
        this.codigo     = codigo;
        this.titulo     = titulo;
        this.anio       = anio;
        this.disponible = true;
    }

    // getCodigo() implemetna el contrato
    @Override
    public String getCodigo() { return codigo; }

    public String  getTitulo()      { return titulo; }
    public int     getAnio()        { return anio; }
    public boolean isDisponible()   { return disponible; }
    public void    setDisponible(boolean d) { this.disponible = d; }

    // getTipo() abstracto ycada subclase lo implementa distinto
    public abstract String getTipo();


    public void mostrarInfo() {
        String estado = disponible ? "disponible" : "prestado";
        System.out.println("[" + getTipo() + "] "
                + titulo + " (" + anio + ") — " + estado);
    }
}