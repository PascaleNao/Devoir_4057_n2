package PatronSingleton;

public class TestSingleton {
    public static void main(String[] args) {
        System.out.println("--- Test du Patron Singleton modifié ---\n");
        
        // creation avec le 3e constructeur 
        System.out.println("1. Appel getInstance(10, 20, \"ConfigInitiale\"):");
        Singleton s1 = Singleton.getInstance(10, 20, "ConfigInitiale");
        s1.affiche();

        //appel avec le 2e constructeur
        System.out.println("\n2. Appel getInstance(5, 9):");
        Singleton s2 = Singleton.getInstance(5, 9);
        s2.affiche();

        //appel avec le constructeur 1 
        System.out.println("\n3. Appel getInstance():");
        Singleton s3 = Singleton.getInstance();
        s3.affiche();

       
        System.out.println("\n--- Vérification de l'unicité ---\n");
        System.out.println("s1 == s2 : " + (s1 == s2)); 
        System.out.println("s1 == s3 : " + (s1 == s3));
        System.out.println("Toutes les variables pointent vers la même instance.");
    }
}
