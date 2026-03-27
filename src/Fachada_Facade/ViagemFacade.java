package Fachada_Facade;

import Subsistemas.*;
import dominioPrincipal.Cliente;
import dominioPrincipal.Reserva;

public class ViagemFacade {

    public Reserva reservarViagem(Cliente cliente, String destino){

        VooService vooService = new VooService();
        TransportService transportService = new TransportService();
        NotificacaoService notificacaoService = new NotificacaoService();
        HotelService hotelService = new HotelService();
        ComprovanteService comprovanteService = new ComprovanteService();


        vooService.reservarVoo(destino);

        hotelService.reservarHotel(destino);

        transportService.reservarTransporte(destino);

        Reserva reserva = comprovanteService.gerarComprovante(destino);

        notificacaoService.enviarConfirmacao(cliente, reserva);

        return reserva;
    }
}