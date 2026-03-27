import Fachada_Facade.ViagemFacade;
import dominioPrincipal.Cliente;

public class Main {

    public static void main(String[] args) {

        System.out.println("================================");
        ViagemFacade facade = new ViagemFacade();
        Cliente cliente1 = new Cliente();
        cliente1.setNome("João");
        cliente1.setEmail("joao@email.com");

        facade.reservarViagem(cliente1, "Recife");

        System.out.println("================================");


        Cliente cliente2 = new Cliente();
        cliente2.setNome("Maria");
        cliente2.setEmail("maria@email.com");

        facade.reservarViagem(cliente2, "São Paulo");

        System.out.println("================================");
            }
        }

