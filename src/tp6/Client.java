package tp6;

import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Client extends Personne {
	private ArrayList<Element> Panier;
	
	public ArrayList<Element> getPanier() {
		return Panier;
	}

	public void setPanier(ArrayList<Element> panier) {
		Panier = panier;
	}

	public static int getIdFacture() {
		return idFacture;
	}

	public static void setIdFacture(int idFacture) {
		Client.idFacture = idFacture;
	}

	private static int idFacture = 0;
	
	public Client(String Nom, int age, String telephone,ArrayList <Element> E) {
		super(Nom,age,telephone);
		this.Panier=E;
	}
	
	public Client(String Nom, int age, String telephone) {
		super(Nom,age,telephone);
	}

	public ArrayList<Element> getElements() {
		return Panier;
	}

	public void setElements(ArrayList<Element> elements) {
		Panier = elements;
	}
	
	public Element trouverArticle (String REF) {
		System.out.println("finding object");
		
		for(int i=0; i<Panier.size();i++) {
			
			if (Panier.get(i).article.reference.equals(REF)){
				return Panier.get(i);
				
			}
			
			
		}
		return null;
		
		
	}
	
	public void AjouterAuPanier(String REF, long QTE,Stock S) {
			
			if (S.trouverArticle(REF)!=null){
				Element E = trouverArticle(REF);
			
				if(E==null) {
					this.Panier.add(E);
					System.out.println("new element have been added");

					}
			
				else {
					E.incrementerQuantite(E.quantite);
					System.out.println("+1");
				
				
				}
			
			
				}
		
			else {
				System.out.println("Element doesn't exist in stock lol");
			}
		
	}
	

	public void mettreAjourQuantite(String REF,long QTE) {
		Element E=trouverArticle(REF);
		if(E==null) {
			System.out.println("doesn't exist in ur panier");

			}
	
		else {
			E.setQuantite(QTE);
		
		
		}
	
	
		
	}
	
	public void supprimerArticle(String REF) {
		Element E=trouverArticle(REF);
		if(E==null) {
			System.out.println("ALREADY doesn't exist in ur panier");

			}
	
		else {
			Panier.remove(E);
		
		
		}
	}
	
	public void annulerCommande() {
		while(Panier.get(1)!=null) {
			Panier.remove(1);
			
		}
		System.out.println("PANIER VIDE!");
		
	}
	
	
	public void afficherMonPanier() {
		System.out.println("------------------- \n PANIER:");
		for(int i=0;i<=Panier.size();i++) {
			Panier.get(i).toString();
			
		}
		System.out.println("------------------- \n END");
	}
	
	
	
	public void afficherStockCroissant(Stock S) {
		
		System.out.println("------------------- \n PANIER:");
		S.afficherCroissant();
		System.out.println("------------------- \n END");
		
	}
	
	public void afficherStockDeCroissant(Stock S) {
		
		System.out.println("------------------- \n PANIER:");
		S.afficherDecroissant();
		System.out.println("------------------- \n END");
		
	}
	
	double genererFacture() {
	    double total = 0;
	    String facture = "Article\tQuantite\tPrix unitaire\n";
	    String path = "eclipse-workspace/TechStore/factures/";
	    String file = path + "Facture_" + idFacture + ".txt";

	    for (Element e : getPanier()) {
	        total += e.getPrixArticle() * e.getQuantite();
	        facture += e.getReferenceArticle()
	                + "\t\t\t" + e.getQuantite()
	                + "\t\t\t" + e.getPrixArticle() + "\n";
	    }
	    facture += "\n------------------------------\n"
	            + "\t\tTotal:\t" + total;

	    BufferedWriter br;
	    try {
	        br = new BufferedWriter(new FileWriter(file));
	        br.write(facture + "\n\n");
	        br.close();
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	    idFacture++;
	    return total;
	}
	
	public void finaliserCommande(Stock S) {
		genererFacture();
		Element E = null;
		Element M = null;
		System.out.println("YOUR FACTURE");
		System.out.println("====================");
		for(int i=0;i<=Panier.size();i++) {
			E = Panier.get(i);
			M = S.trouverArticle(E.getReferenceArticle());
			if (M.quantite < E.quantite) {
			
			System.out.println("OUT OF STOCK DECREASE UR QTE");
			break;
			}
			M.quantite = M.quantite - E.quantite; 
			E.toString();			
		}
	}
	@Override
	public String toString() {
		return "Client [Panier=" + Panier + ", getNom()=" + getNom() + ", getAge()=" + getAge() + ", getTelephone()="
				+ getTelephone() + "]";
	}
	
	
}
	
