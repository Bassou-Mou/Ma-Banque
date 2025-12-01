import java.rmi.Naming;
import java.util.Scanner;

public class ClientBanque {
    public static void main(String[] args)  {

      try {
          Compte serveur = (Compte) Naming.lookup("rmi://localhost/MaBanque");
          Scanner input = new Scanner(System.in);
          System.out.println("--- Bienvenue à la Banque RMI ---");
          while(true){
              System.out.println("\nQue voulez-vous faire ?");
              System.out.println("1. Consulter mon solde");
              System.out.println("2. Faire un Dépôt");
              System.out.println("3. Faire un Retrait");
              System.out.println("4. Quitter");
              System.out.print("Votre choix > ");
              int choix;
              try{
                  choix = Integer.parseInt(input.nextLine());
              }catch (Exception e){
                  System.out.println("Erreur : Veuillez entrer un chiffre.");
                  continue;
              }
              switch(choix){
                  case 1:
                      double solde = serveur.obtenirSolde();
                      System.out.println(">>> Votre solde actuel est de : " + solde + " €");
                      break;
                  case 2:
                      System.out.print("Montant à déposer : ");
                      double depot = Double.parseDouble(input.nextLine());
                      serveur.deposer(depot);
                      System.out.println(">>> Dépôt effectué.");
                      break;
                  case 3:
                      System.out.print("Montant à retirer : ");
                      double retrait = Double.parseDouble(input.nextLine());
                      try {
                          serveur.retirer(retrait);
                          System.out.println(">>> Retrait effectué avec succès.");
                      } catch (Exception e) {
                          System.out.println(">>> ERREUR : " + e.getMessage());
                      }
                      break;
                  case 4:
                      System.out.println("Au revoir !");
                      System.exit(0);
                      break;
                  default:
                      System.out.println("Choix invalide, réessayez.");
              }


          }
      }catch(Exception e) {
          System.err.println("Erreur critique du client : " + e.getMessage());
          e.printStackTrace();
      }
    }
}
