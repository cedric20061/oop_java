package tests;

import models.Drone;
import models.Rescuer;
import java.util.*;

public class Tests {
    public static void main(String[] args) {
        // --- Tests Drone ---
        Drone drone1 = new Drone("D1", 0, 0, 0);
        Drone drone2 = new Drone("D2", 5, 5, 5);

        drone1.startDrone();
        drone1.moveDrone(3, 4, 2);

        System.out.println("Drone " + drone1.getRef() + " distance: " + drone1.getDistanceFromInit());

        drone1.alertIfTooClose(drone2, 10);
        drone2.alertIfTooClose(drone1, 10);

        // --- Tests Rescuer ---
        List<Rescuer> rescuers = new ArrayList<>();
        rescuers.add(new Rescuer("Durand", "Paul", 25, "Plongeur"));
        rescuers.add(new Rescuer("Martin", "Julie", 30, "Médecin"));
        rescuers.add(new Rescuer("Dupont", "Alex", 22, "Pilote"));

        Rescuer found = findRescuerByName("Martin", rescuers);
        if (found != null) {
            System.out.println("Sauveteur trouvé :");
            found.printRescuer();
        } else {
            System.out.println("Aucun sauveteur trouvé avec ce nom.");
        }

        // Test modification avec contrôle
        Rescuer r = rescuers.get(0);
        r.setName("Jo"); // invalide
        r.setFirstName("Jean-Michel"); // valide
        r.setAge(17); // invalide
        r.printRescuer();

        System.out.println("✅ Tous les tests exécutés avec succès.");
    }
    public static Rescuer findRescuerByName(String name, List<Rescuer> rescuers) {
    	Rescuer found = null;
    	for(int i=0; i<rescuers.size(); i++) {
    		if(rescuers.get(i).getName().equals(name)) {
    			found =rescuers.get(i);
    		}
    	}
    	return found;
    }
}
