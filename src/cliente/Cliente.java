package cliente;
public class Cliente {
   
    public int clienteID = 0;
    public boolean clienteNuovo = false; 
    public double totaleAcquisti = 0.0; 

   
    public void displayInfoCliente() {
        System.out.println("ID Cliente: " + clienteID);
        System.out.println("Cliente nuovo: " + clienteNuovo);
        System.out.println("Totale acquisti (euro): " + totaleAcquisti);
    } 
} 