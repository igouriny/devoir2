package programme;

import javax.swing.SwingUtilities;

import modele.reseau.GestionnaireReseau;
import vue.CadrePrincipal;

public class ProgrammePrincipal {

	public static void main(String[] args){

		Thread t2 = new Thread(GestionnaireReseau.getInstance());
		t2.start();

		SwingUtilities.invokeLater(new CadrePrincipal());

	}
}
