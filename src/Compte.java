import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Compte extends Remote {
    void deposer(double montant) throws RemoteException;
    void retirer(double montant) throws RemoteException;
    double obtenirSolde() throws RemoteException;
}
