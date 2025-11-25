package modele.gestionnaires;

/**
 * Gestionnaire du jeu, impl�mente les fonctionnalit�s associ�s aux r�gles de la partie
 * jeux, tel que l'achat de IMSI et le pointage.
 * 
 * Impl�ment� comme un singleton
 * 
 * @author Fred Simard | ETS
 * @version H21
 */

import modele.physique.Carte;
import modele.physique.Position;
import modele.reseau.GestionnaireReseau;
import observer.MonObservable;

public class GestionnaireJeu extends MonObservable{
	
	// �conomie du jeu
	public static int NB_IMSI_DEPART = 1;
	public static int COUT_IMSI = 10;
	
	// attributs associ�s au IMSI
	private final int nbUnite = NB_IMSI_DEPART;
	private final int nbUnitePlace = 0;
	
	// pointage
	private final int nbPoints = 0;

	// r�f�rence au gestionnaire r�seau
	private final GestionnaireReseau reseau;
	
	/*----------------------------
	 * Impl�mentation Singleton
	 *-------------------- --------
	 */
	
	// instance (impl�mentation singleton)
	private static final GestionnaireJeu instance = new GestionnaireJeu();

	// constructeur priv�e (impl�mentation singleton)
	private GestionnaireJeu(){
		reseau = GestionnaireReseau.getInstance();
	}

	// accesseur instance (impl�mentation singleton)
	public static GestionnaireJeu getInstance() {
		return instance;
	}
}
