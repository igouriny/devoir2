package vue;

/**
 * Panneau affichant le r�seau cellulaire � l'�cran et traitant les clics de souris.
 * 
 * @author Fred Simard | ETS
 * @revision hiver 2021
 */

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;

import javax.swing.JPanel;

import modele.gestionnaires.GestionnaireJeu;
import modele.physique.Carte;
import modele.physique.Position;
import modele.reseau.Antenne;
import modele.reseau.Cellulaire;
import modele.reseau.GestionnaireReseau;
import observer.MonObserver;

@SuppressWarnings("serial")
public class PanneauDessin extends JPanel implements MonObserver {

	private static final int RAYON_ANTENNE = 20;
	private static final int RAYON_INDIVIDU = 10;
	
	Dimension taille = new Dimension();
	GestionnaireReseau reseau = GestionnaireReseau.getInstance();
	GestionnaireJeu jeu = GestionnaireJeu.getInstance();
	
	/**
	 * Constructeur du panneau
	 * @param taille du dessin
	 */
	public PanneauDessin(Dimension taille) {
		
		// initialise la taille du panneau
		this.taille.width = (int) Carte.DIMENSION_JEU.getX();
		this.taille.height = (int) Carte.DIMENSION_JEU.getY(); 
		this.setPreferredSize(this.taille);
		initDessin();
		
		// s'attache au r�seau
		reseau.attacherObserver(this);
		
	}
	
	/**
	 * initialise le dessin
	 */
	private void initDessin(){
		
		validate();
		repaint();		
	}
	
	/**
	 * Callback pour dessiner dans le panneau dessin
	 */
	public void paintComponent(Graphics g) {

		// convertie en engin graphique 2D
		Graphics2D g2 = (Graphics2D) g;
		
		// appel au paint de base
		super.paintComponent(g);
		// efface l'écran
		g2.clearRect(0, 0, taille.width, taille.height);
		
		dessineCellulaires(g2);
		dessineAntennes(g2);

        //gets rid of the copy
        g2.dispose();
	}
	
	/**
	 * M�thode pour dessiner les cellulaires � l'�cran
	 * @param g engin graphique
	 */
	private void dessineCellulaires(Graphics g) {
		
		ArrayList<Cellulaire> cellulaires = reseau.getCellulaires();
		
		for(Cellulaire cellulaire : cellulaires) {
			
			Position position = cellulaire.getPosition();
			
			if(cellulaire.estCriminel()) {
				if(cellulaire.estConnecte()) {
					g.setColor(Color.RED);
				}else {
					g.setColor(Color.BLUE);
				}
				
			}else {
				g.setColor(Color.BLUE);
			}
			
			g.fillOval((int)position.getX()-RAYON_INDIVIDU, (int)position.getY()-RAYON_INDIVIDU, 2*RAYON_INDIVIDU, 2*RAYON_INDIVIDU);	

			// affiche les liens cellulaires-antenne (contribution: Mathieu S�vigny-Lavall�e)
			g.drawLine((int)cellulaire.getPosition().getX(),(int)cellulaire.getPosition().getY(), (int)cellulaire.getAntenneConnecte().getPosition().getX(),(int)cellulaire.getAntenneConnecte().getPosition().getY());
			
		}
		
	}

	/**
	 * M�thode pour dessiner les antennes � l'�cran
	 * @param g engin graphique
	 */
	private void dessineAntennes(Graphics g) {

		ArrayList<Antenne> antennes = reseau.getAntennes();
		
		for(Antenne antenne : antennes) {

			Position position = antenne.getPosition();

			g.setColor(Color.DARK_GRAY);
			
			g.fillOval((int)position.getX()-RAYON_ANTENNE, (int)position.getY()-RAYON_ANTENNE, 2*RAYON_ANTENNE, 2*RAYON_ANTENNE);	
			
		}
	}

	/**
	 * Callback demandant de rafra�chir l'�cran
	 */
	@Override
	public void avertir() {
		validate();
		repaint();		
	}
	
}
