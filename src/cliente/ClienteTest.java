package cliente;
public class ClienteTest {
    public static void main(String args[]) {
        Cliente cliente1 = new Cliente();
        cliente1.clienteID = 2026;
        cliente1.clienteNuovo = true;     
        cliente1.totaleAcquisti = 0.0;

        Cliente cliente2 = new Cliente();
        cliente2.clienteID = 2026;
        cliente2.clienteNuovo = false;     
        cliente2.totaleAcquisti = 123.45;

        cliente1.displayInfoCliente();
        cliente2.displayInfoCliente();
    }
}