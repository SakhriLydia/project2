package RMI;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ServeurInversion extends UnicastRemoteObject implements ServiceInversion {
	
	public ServeurInversion() throws RemoteException {
		super();
	}
	
	
	
	//implementation
	@Override
	public String inverserChaine(String chaine) throws RemoteException {
		System.out.println("La chaine de caractere a inverser:" +chaine);
		
		
        StringBuilder sb = new StringBuilder(chaine);
        
        String chaineInversee = sb.reverse().toString();
        
        System.out.println("-> Chaîne inversée renvoyée : " + chaineInversee);
        return chaineInversee;	
	}
	
	
	
	
	
	
	public static void main (String[] args) {
		final int port = 1099;
		
		
		
		try {
			
			System.setProperty("java.rmi.server.hostname","127.0.0.1");
			Registry registre = LocateRegistry.createRegistry(port);
			System.out.println("registre créé avec succès sur le port" +port);
			
	
			ServeurInversion service = new ServeurInversion();// ob dis
			registre.rebind("service", service);//ref ob dis
			System.out.println("serveur pret!");  
		} catch (RemoteException e) {
			
			e.printStackTrace();
		}
		
		
	}

}