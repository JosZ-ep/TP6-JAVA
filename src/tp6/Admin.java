package tp6;


public class Admin extends Personne {
	private Stock Stock;
	
	public Admin(String Nom, int age, String telephone, Stock S) {
		super(Nom,age,telephone);
		this.Stock = S;
	}
	
	public Admin(String Nom, int age, String telephone) {
		super(Nom,age,telephone);
	}
	
	public Stock getStock() {
		return Stock;
	}
	public void setStock(Stock stock) {
		Stock = stock;
	}
	
	public void ajouterArticle(Stock S,Article A, long QTE){
		S.ajouterArticle(A,QTE);
		
	}
	
	public void ajouterArticle(Stock S,String nom,double prix, long QTE){
		S.ajouterArticle(nom,prix,QTE);
		
	}
	
	public void modifierArticle(Stock S,String REF,String nom, double prix,long QTE) {
		S.modifierArticle(REF, nom,prix,QTE);
		
	}
	
	public void supprimerArticle(Stock S,String REF) {
		S.supprimerArticle(REF);
	}
	
	public void afficherStock(Stock S) {
		S.toString();
	}

	@Override
	public String toString() {
		return "Admin [Stock=" + Stock + ", getNom()=" + getNom() + ", getAge()=" + getAge() + ", getTelephone()="
				+ getTelephone() + "]";
	}
	
	
	
	
	
	
	
}
