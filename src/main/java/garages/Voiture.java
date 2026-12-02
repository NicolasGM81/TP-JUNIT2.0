package garages;

import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

import java.io.PrintStream;
import java.util.*;

/**
 * Représente une voiture qui peut être stationnée dans des garages.
 */
@RequiredArgsConstructor
@ToString
public class Voiture {

	@Getter
	@NonNull
	private final String immatriculation;
	@ToString.Exclude // On ne veut pas afficher les stationnements dans toString
	private final List<Stationnement> myStationnements = new LinkedList<>();

	/**
	 * Fait rentrer la voiture au garage
	 * Précondition : la voiture ne doit pas être déjà dans un garage
	 *
	 * @param g le garage où la voiture va stationner
	 * @throws IllegalStateException Si déjà dans un garage
	 */
	public void entreAuGarage(Garage g) throws IllegalStateException {
		// Et si la voiture est déjà dans un garage ?
		if(this.estDansUnGarage()){
				throw new IllegalStateException("La voiture est déjà dans un garage");
		}

		Stationnement s = new Stationnement(this, g);
		myStationnements.add(s);
	}

	/**
	 * Fait sortir la voiture du garage
	 * Précondition : la voiture doit être dans un garage
	 *
	 * @throws IllegalStateException si la voiture n'est pas dans un garage
	 */
	public void sortDuGarage() throws IllegalStateException {
		// TODO: Implémenter cette méthode
		if(!this.estDansUnGarage()){
			throw new IllegalStateException("La voiture n'est pas dans le garage");
		}
		// Trouver le dernier stationnement de la voiture
		Stationnement stationnement = myStationnements.get(myStationnements.size()-1);
		// Terminer ce stationnement
		stationnement.terminer();
	}

	/**
	 * Calcule l'ensemble des garages visités par cette voiture
	 *
	 * @return l'ensemble des garages visités par cette voiture
	 */
	public Set<Garage> garagesVisites() {
		// TODO: Implémenter cette méthode
		Set<Garage> garages = new HashSet<>();
		for (int i=0; i<myStationnements.size(); i++){
			Stationnement stationnement = myStationnements.get(i);
			Garage garage = stationnement.getGarageVisite();
			garages.add(garage);
		}
		return garages;
	}	

	/**
	 * Détermine si la voiture est actuellement dans un garage
	 *
	 * @return vrai si la voiture est dans un garage, faux sinon
	 */
	public boolean estDansUnGarage() {
		// TODO: Implémenter cette méthode
		if(myStationnements.isEmpty() == true){
			return false;
		}
		Stationnement dernier = myStationnements.get(myStationnements.size() - 1);
		return dernier.estEnCours();
		
		//throw new UnsupportedOperationException("Pas encore implémenté");
		// Vrai si il y a des stationnements et le dernier stationnement est en cours
	}

	/**
	 * Pour chaque garage visité, imprime le nom de ce garage suivi de la liste des
	 * stationnements dans ce garage
	 * <br>
	 * Exemple :
	 *
	 * <pre>
	 * Garage(name=Universite Champollion Albi):
	 * 		Stationnement{ entree=13/11/2024, sortie=13/11/2024 }
	 * Garage(name=ISIS Castres):
	 * 		Stationnement{ entree=13/11/2024, sortie=13/11/2024 }
	 * 		Stationnement{ entree=13/11/2024, en cours }
	 * </pre>
	 *
	 * @param out l'endroit où imprimer (ex: System.out pour imprimer dans la
	 *            console)
	 */

	public void imprimeStationnements(PrintStream out) {
		Set<Garage>garages= this.garagesVisites();
		// TODO: Implémenter cette méthode
		for(Garage garage : garages){
			out.println(garage + ":");
			for (Stationnement stationnement :myStationnements){
					if(stationnement.getGarageVisite().equals(garage)){
						out.println("     " + stationnement);
					}
			}
		}
		// Utiliser les méthodes toString() de Garage et Stationnement

	}

}
