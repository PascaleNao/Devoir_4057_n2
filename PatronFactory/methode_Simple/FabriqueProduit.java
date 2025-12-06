package PatronFactory.methode_Simple;

public class FabriqueProduit {
    
    
    public static Produit creerProduit(String type) {
        if (type.equalsIgnoreCase("A")) {
            return new ProduitA();
        } else if (type.equalsIgnoreCase("B")) {
            return new ProduitB();
        } else if (type.equalsIgnoreCase("C")) {
            return new ProduitC(); //Instanciation du nuveau produit
        } else {
            throw new IllegalArgumentException("Type de produit inconnu : " + type);
        }
    }
}
