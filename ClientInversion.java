package RMI;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;


public class ClientInversion { 

    
    private static ServiceInversion serviceDistant = null; 
    private static final String HOST = "localhost";
    private static final int PORT = 1099;
    
    public static void main(String[] args) {
       
        System.out.println("--- Client RMI (Console) pour Service d'Inversion ---");
        
        // 1. Connection
        if (connectToServer()) {
            // 2. Interaction
            processInteraction();
        } else {
            System.err.println("Le client ne peut pas fonctionner sans connexion au serveur.");
        }
    }

    
    private static boolean connectToServer() {
        System.out.println("\nTentative de connexion au Serveur RMI...");
        try {
        	
            // Obtient le registre RMI
            Registry registre = LocateRegistry.getRegistry(HOST, PORT);
            
            // Recherche et cast de l'objet distant (Stub)
            serviceDistant = (ServiceInversion) registre.lookup("service");                                               
            
            System.out.println("Statut : Connexion établie à " + HOST + ":" + PORT + ".");
            return true;
            
        } catch (RemoteException | NotBoundException e) {
            System.err.println("Statut : Échec de la connexion. Serveur RMI éteint ou service introuvable.");
            // e.printStackTrace(); // Uncomment for detailed error
            return false;
        }
    }
    
   
    private static void processInteraction() {
        if (serviceDistant == null) return;
        
        Scanner scanner = new Scanner(System.in);
        String input = "";

        System.out.println("\n--------------------------------------------------");
        System.out.println("Interface Prête. Entrez 'exit' pour quitter.");
        
        while (true) {
            System.out.print("\nChaîne à inverser > ");
            input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            String chaineOriginale = input.trim();
            if (chaineOriginale.isEmpty()) {
                System.out.println("Veuillez saisir du texte.");
                continue;
            }

            try {
                // Appel de la méthode distante
                String chaineInversee = serviceDistant.inverserChaine(chaineOriginale);
                
                System.out.println("-> Chaîne inversée: " + chaineInversee);
                
            } catch (RemoteException e) {
                // Déconnexion ou erreur réseau
                System.err.println("Statut : Communication perdue. Serveur RMI déconnecté.");
                break;
            }
        }
        
        scanner.close();
        System.out.println("Client RMI déconnecté. Au revoir!");
    }
}