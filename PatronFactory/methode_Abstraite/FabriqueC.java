package PatronFactory.methode_Abstraite;

import PatronFactory.methode_Simple.Produit;
import PatronFactory.methode_Simple.ProduitC;

public class FabriqueC extends FabriqueAbstraite {
    @Override
    public Produit creerProduit() {
        return new ProduitC(); // Crée le 3ème produit
    }
}
