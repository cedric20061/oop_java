package models;

public class Rescuer {
	private String name;
	private String firstName;
	private int age;
	private String speciality;

	public Rescuer(String n, String f, int a, String s) {
		if (n != null && n.length() >= 3 && n.length() <= 30) {
			name = n;
		} else {
			System.out.println("Nom invalide, défini par défaut à 'Inconnu'");
			name = "Inconnu";
		}

		if (f != null && f.length() >= 3 && f.length() <= 30) {
			firstName = f;
		} else {
			System.out.println("Prénom invalide, défini par défaut à 'Inconnu'");
			firstName = "Inconnu";
		}

		if (a >= 18) {
			age = a;
		} else {
			System.out.println("Âge invalide, mis automatiquement à 18 ans");
			age = 18;
		}

		speciality = s;
	}


	public String getName() {
		return name;
	}
	public String getFirstName() {
		return firstName;
	}
	public int getAge() {
		return age;
	}
	public String getSpeciality() {
		return speciality;
	}
	public void setName(String newName) {
		if (newName == null || newName.length() < 3 || newName.length() > 30) {
			System.out.println("Le nom doit contenir entre 3 et 30 caractères.");
		}
	}

	public void setFirstName(String newFirstName) {
		if (newFirstName == null || newFirstName.length() < 3 || newFirstName.length() > 30) {
			System.out.println("Le prénom doit contenir entre 3 et 30 caractères.");
		}
	}

	public void setAge(int newAge) {
		if(newAge>=18) {
			this.age = newAge;
		}else {
			System.out.println("Le sauveteur doit être majeur");
		}

	}
	public void setSpeciality(String newSpe) {
		this.speciality = newSpe;
	}
	public void printRescuer() {
		System.out.println(name + " " + firstName + " - " + age + " - " + speciality);
	}
}
