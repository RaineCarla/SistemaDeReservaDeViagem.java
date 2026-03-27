package Subsistemas;

import dominioPrincipal.Reserva;

public class ComprovanteService {

    public Reserva gerarComprovante(String destino) {
        Reserva r = new Reserva();
        r.setDestino(destino);
        System.out.println("Comprovante gerado");
        return r;
    }
}