package PatronFactory.methode_Abstraite;

import PatronFactory.methode_Simple.Produit;
import PatronFactory.methode_Simple.ProduitB;

public class FabriqueB extends FabriqueAbstraite {
    @Override
    public Produit creerProduit() {
        return new ProduitB();
    }
}
