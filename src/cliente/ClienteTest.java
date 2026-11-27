package cliente;
public class ClienteTest {
    public static void main (String args[]) {
        Cliente mioCliente = new Cliente();

        
        mioCliente.clienteID = 2026;
        mioCliente.clienteNuovo = true;
        mioCliente.totaleAcquisti = 123.45;

        mioCliente.displayInfoCliente();
    }
}