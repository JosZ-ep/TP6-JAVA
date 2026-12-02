package tp6;
import java.util.Scanner;
import tp6.Stock;
import tp6.Client;
public class Test {
	
	public void ConsoleGerant(Stock S,Admin A) {
		    Scanner scan = new Scanner(System.in);
		    int choice = -1;
		    String REF, nom;
		    double prix;
		    long QTE;

		    while (choice != 6) {
		        System.out.println("Bonjour cher Admin");
		        System.out.println("— 0 : Ajouter un article au stock\n"
		                + "— 1 : Modifier un article\n"
		                + "— 2 : Supprimer un article\n"
		                + "— 3 : Afficher le stock\n"
		                + "— 4 : Afficher le stock (prix croissant)\n"
		                + "— 5 : Afficher le stock (prix décroissant)\n"
		                + "— 6 : Quitter");

		        choice = scan.nextInt();

		        switch (choice) {
		        case 0:
		            System.out.println("Ajout article (nom prix quantite) :");
		            nom = scan.next();
		            prix = scan.nextDouble();
		            QTE = scan.nextLong();
		            A.ajouterArticle(S,nom, prix, QTE);
		            break;
		        case 1:
		            System.out.println("Modifier article (reference nom prix quantite) :");
		            REF = scan.next();
		            nom = scan.next();
		            prix = scan.nextDouble();
		            QTE = scan.nextLong();
		            A.modifierArticle(S,REF, nom, prix, QTE);
		            break;
		        case 2:
		            System.out.println("Supprimer article (reference) :");
		            REF = scan.next();
		            A.supprimerArticle(S,REF);
		            break;
		        case 3:
		            System.out.println("Stock :");
		            A.afficherStock(S);
		            break;
		        case 4:
		            A.getStock().afficherCroissant();
		            break;
		        case 5:
		            A.getStock().afficherDecroissant();
		            break;
		        case 6:
		            System.out.println("Au revoir");
		            break;
		        default:
		            System.out.println("Choix invalide");
		        }
		    }
		}
	public void ConsoleClient(Stock S,Client C) {
		
		System.out.println("Bonjour cher/chère client(e)");
		int choice = -1;
		Scanner scan = new Scanner (System.in);
		while (choice != 7) {
		System.out.println("— 0 : Ajouter un article au panier\r\n"
				+ "— 1 : Consulter mon panier\r\n"
				+ "— 2 : Consulter les articles en stock\r\n"
				+ "— 3 : Mettre à jour la quantité d’un article dans le panier\r\n"
				+ "— 4 : Supprimer un article du panier\r\n"
				+ "— 5 : Finaliser la commande\r\n"
				+ "— 6 : Annuler la commande\r\n"
				+ "— 7 : Quitte");
		
		choice = scan.nextInt();
		
		long  QTE;
		String REF;
	
		
		switch(choice) {
		case 0:
			System.out.println("Ajout Panier");
			QTE = scan.nextLong();
			REF = scan.next();
			C.AjouterAuPanier(REF,QTE,S);
			
		case 1:
			System.out.println("Consulter panier ");
			C.afficherMonPanier();
			
		case 2:
			System.out.println("Consulter les articles en stock");
			S.toString();
		case 3:
			System.out.println("Metter a jour la quantite d'un article dans le panier");
			REF = scan.next();
			QTE = scan.nextLong();
			C.mettreAjourQuantite(REF,QTE);
		case 4:
			System.out.println("Supprimer un article du panier");
			REF = scan.next();
			C.supprimerArticle(REF);
		case 5:
			System.out.println("Finaliser la cmd");
			C.finaliserCommande(S);
		case 6:
			System.out.println("Annuler la commande");
			C.annulerCommande();
		case 7: 
			
		}
		}
	}
	
	public Stock Data() {
		Stock S=new Stock();
	    S.ajouterArticle(new Article(1, "Laptop",   Article.genererReference("Laptop", 1),   1500.0), 10);
	    S.ajouterArticle(new Article(2, "Mouse",    Article.genererReference("Mouse", 2),      25.5), 50);
	    S.ajouterArticle(new Article(3, "Keyboard", Article.genererReference("Keyboard", 3),   60.0), 30);
	    S.ajouterArticle(new Article(4, "Screen",   Article.genererReference("Screen", 4),    300.0), 15);
	    S.ajouterArticle(new Article(5, "Headset",  Article.genererReference("Headset", 5),    80.0), 20);
	    return S;
	}
	public void main(String[] args) {
		Stock S=Data();
		Client C = new Client("99",9,"99");
		Admin A = new Admin("00",0,"00");
		
		Home(S,A,C);
	}
	
	public void Home(Stock S,Admin A,Client C) {
		Scanner scan = new Scanner(System.in);
	    int choice = -1;
		while (choice != 0) {
	        System.out.println("Bonjour cher Admin");
	        System.out.println("-1 Gerant /n -2 Client /n -3 EXIT");

	        choice = scan.nextInt();
		
		
	
		switch(choice) {
			
		case 1:
			System.out.println("MODE GERANT");
			ConsoleGerant(S,A);
		case 2:
			System.out.println("MODE CLIENT");
			ConsoleClient(S,C);
		case 3:
			System.out.println("EXIT");
			break;
		}}
}
}
