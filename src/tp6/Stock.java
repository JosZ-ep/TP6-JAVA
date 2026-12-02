package tp6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;


public class Stock {

    private ArrayList<Element> Elements;

    public Stock() {
        this.Elements = new ArrayList<Element>();
    }

    public Stock(ArrayList<Element> E) {
        this.Elements = E;
    }

    public ArrayList<Element> getElements() {
        return Elements;
    }

    public void setElements(ArrayList<Element> elements) {
        this.Elements = elements;
    }

    public ArrayList<Element> getArticleList() {
        return this.Elements;
    }

    public void setArticleList(ArrayList<Element> E) {
        this.Elements = E;
    }

    // number of different articles
    public int getArticleNb() {
        return Elements.size();
    }

    // total quantity of everything (your old getArticleNb)
    public long getQuantiteTotale() {
        long res = 0;
        for (int i = 0; i < Elements.size(); i++) {
            res += Elements.get(i).quantite;
        }
        return res;
    }

    public void ajouterArticle(Article art, long QUA) {
        this.Elements.add(new Element(art, QUA));
    }

    public void ajouterArticle(String Name, double prix, long QUA) {
        this.Elements.add(new Element(Name, prix, QUA));
    }

    public Element trouverArticle(String REF) {
        for (int i = 0; i < Elements.size(); i++) {
            if (Elements.get(i).article.reference.equals(REF)) {
                return Elements.get(i);
            }
        }
        return null;
    }

    public void modifierArticle(String Name, String REF, double prix, long QUA) {
        Element E = trouverArticle(REF);
        if (E == null) {
            System.out.println("Article not found: " + REF);
            return;
        }
        E.article.setNom(Name);
        E.article.setPrix(prix);
        E.setQuantite(QUA);
    }

    public void modifierArticle(String Name, String REF, long QUA) {
        Element E = trouverArticle(REF);
        if (E == null) {
            System.out.println("Article not found: " + REF);
            return;
        }
        E.article.setNom(Name);
        E.setQuantite(QUA);
    }

    public void supprimerArticle(String REF) {
        Element E = trouverArticle(REF);
        if (E != null) {
            Elements.remove(E);
        }
    }

    public void incrementerQuantiteArticle(String REF, long QUA) {
        Element E = trouverArticle(REF);
        if (E != null) {
            E.incrementerQuantite(QUA);
        }
    }

    public void decrementerQuantiteArticle(String REF, long QUA) {
        Element E = trouverArticle(REF);
        if (E != null) {
            E.decrementerQuantite(QUA);
        }
    }

    public String msg() {
        String Message = "";
        for (int i = 0; i < Elements.size(); i++) {
            Message = Message + Elements.get(i).toString() + "\n";
        }
        return Message;
    }

    public String toString(Element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++)
            articleDescription += articleTable[i].toString() + "\n";
        return articleDescription;
    }

    public Element[] filtrerPrix() {
        Element[] articleTable = new Element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++) {
            articleTable[i] = Elements.get(i);
        }
        Arrays.sort(articleTable);
        return articleTable;
    }

    public void afficherCroissant() {
        Element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }

    public void afficherDecroissant() {
        Element[] articleTable = filtrerPrix();
        for (int i = articleTable.length - 1; i >= 0; i--) {
            System.out.println(articleTable[i]);
        }
    }

    @Override
    public String toString() {
        return msg();
    }
    
    
}


