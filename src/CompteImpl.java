import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;

public class CompteImpl extends UnicastRemoteObject implements Compte {

    private double solde;
    public CompteImpl() throws RemoteException {
        super();
        this.solde = 100;
    }

    @Override
    public void deposer(double montant) throws RemoteException {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) { e.printStackTrace(); }

        this.solde += montant;
        System.out.println("Dépôt : " + montant + " | Nouveau solde : " + this.solde);

    }

    @Override
    public synchronized void retirer(double montant) throws RemoteException {
        System.out.println("Demande de retrait de : " + montant);

            if ( this.solde >= montant  ){
                try {
                    System.out.println("Vérification OK... Attente avant validation...");
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                solde -= montant;
                System.out.println("Retrait effectué. Nouveau solde : " + this.solde);
            }else{
                System.out.println("   Refusé ! Solde insuffisant (" + this.solde + ")");
                throw new RemoteException("Solde insuffisant !");            }
    }


    @Override
    public double obtenirSolde() throws RemoteException {
        return this.solde;
    }
    public static void main(String[] args) {
        try{
            LocateRegistry.createRegistry(1099);
            CompteImpl compte = new CompteImpl();
            Naming.rebind("MaBanque", compte);
            System.out.println("Banque ouverte. Solde initial : 100.0");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
