package PatronFactory.methode_Abstraite;

import PatronFactory.methode_Simple.Produit;

public class methodeClient {
    public static void main(String[] args) {
        System.out.println("--- Patron Factory (Méthode Abstraite/Factory Method) ---");
        
        
        FabriqueAbstraite fabriqueA = new FabriqueA();
        Produit p1 = fabriqueA.creerProduit();
        p1.operation();

        //Utilisation de la nouvelle FabriqueC
        FabriqueAbstraite fabriqueC = new FabriqueC(); 
        Produit p3 = fabriqueC.creerProduit();
        p3.operation();
        
        FabriqueAbstraite fabriqueB = new FabriqueB();
        Produit p2 = fabriqueB.creerProduit();
        p2.operation();
    }
}
