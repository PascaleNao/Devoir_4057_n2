package PatronFactory.methode_Simple;

public class methodeClient {
    public static void main(String[] args) {
        System.out.println("--- Patron Factory (Méthode Simple) ---");
        
        
        Produit p1 = FabriqueProduit.creerProduit("A");
        p1.operation();

        //Utilisation du 3ème produit
        Produit p3 = FabriqueProduit.creerProduit("C");
        p3.operation();
        
        Produit p2 = FabriqueProduit.creerProduit("B");
        p2.operation();
    }
}
