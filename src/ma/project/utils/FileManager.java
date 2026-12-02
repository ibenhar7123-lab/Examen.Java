package ma.project.utils;

import java.util.List;

import ma.project.entities.Vehicule;

public static  class FileManager {
		public abstract void exporterVehicules(
			List<Vehicule> vehicules , String chemin);
public static void afficherFichier(String chemin);

}
