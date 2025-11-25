package modele.reseau;

/**
 * Interface permettant d'unifier la construction des �l�ments cellulaires du syst�me.
 * 
 * @author Fred Simard | ETS
 * @revision hiver 2021
 */
import modele.communication.Message;

public interface UniteCellulaire {

	int appeler(String numeroAppele, String numeroAppelant, Antenne antenneConnecte);
	Cellulaire repondre(String numeroAppele, String numeroAppelant, int numeroConnexion);

	void finAppelLocal(String numeroAppele, int numeroConnexion);
	void finAppelDistant(String numeroAppele, int numeroConnexion);
	
	void envoyer(Message msg, int numeroConnexion);
	void recevoir(Message msg);
	
}
