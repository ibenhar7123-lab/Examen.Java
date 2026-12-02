package ma.project.utils;

import java.io.IOException;
import java.io.Serializable;
import java.util.List;

public class SerializationUtil {
public static <T extends Serializable> void sauvegarder(
		List<T> objets, String fichier)
throws IOException {
}
public static <T extends Serializable> 
		List<T> charger(String fichier)
throws IOException, ClassNotFoundException {
}
}


