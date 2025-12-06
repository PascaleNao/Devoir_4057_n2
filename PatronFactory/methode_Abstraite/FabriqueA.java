package PatronFactory.methode_Abstraite;

import PatronFactory.methode_Simple.Produit;
import PatronFactory.methode_Simple.ProduitA;

public class FabriqueA extends FabriqueAbstraite {
    @Override
    public Produit creerProduit() {
        return new ProduitA();
    }
}
