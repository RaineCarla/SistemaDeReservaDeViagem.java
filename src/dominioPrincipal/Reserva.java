package dominioPrincipal;

public class Reserva {

    private String destino;
    private String codigo;

    public Reserva() {
        this.codigo = "RES 123";
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getCodigo() {
        return codigo;
    }
}