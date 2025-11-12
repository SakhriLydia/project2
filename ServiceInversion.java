package RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServiceInversion extends Remote {
	
	//sign de la methode
	String inverserChaine(String chaine)throws RemoteException;
	    
}