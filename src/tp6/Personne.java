package tp6;

public class Personne {
	private String nom;
	private int age;
	private String Telephone;
	
	public Personne(String nom, int age, String Telephone) {
	
	this.nom = nom;
	this.age = age;
	this.Telephone = Telephone;
	}
	
	public Personne(String nom, int age) {
		this.nom = nom;
		this.age = age;
	}
	
	public String getNom() {
	return nom;
	}
	public int getAge() {
	return age;
	}
	
	public String getTelephone() {
		return this.Telephone;
	}
	@Override
	public String toString() {
	return "Nom : " + nom + ", âge : " + age;
	}
}

