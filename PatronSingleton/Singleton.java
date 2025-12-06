package PatronSingleton;


public final class Singleton {
    private static Singleton instance = null;

    private int x = 0;
    private int y = 0;
    private String nom = ""; 

    
    private Singleton() { 
        this.nom = "Instance par défaut (C1)";
    }

    //Constructeur 2(avec x et y)
    private Singleton(int x, int y) {
        this.x = x;
        this.y = y;
        this.nom = "Instance (C2)";
    }

    //  Constructeur 3(avec x, y et un nom)
    private Singleton(int x, int y, String nom) {
        this.x = x;
        this.y = y;
        this.nom = nom; // Initialisation du nouvel attribut
    }

    
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

    //méthode d'accès à l'instance
    public static Singleton getInstance(int x, int y) {
        if (instance == null) {
            instance = new Singleton(x, y);
        }
        return instance;
    }
    
    //nouvelle méthode d'accès à l'instance
    public static Singleton getInstance(int x, int y, String nom) {
        // L'objet est créé UNIQUEMENT s'il n'existe pas déjà
        if (instance == null) {
            instance = new Singleton(x, y, nom); 
        }
        return instance; 
    }

    //méthode d'affichage
    public void affiche() {
        System.out.printf("Je suis l'instance unique: Nom = %s, x = %d, y = %d\n", this.nom, this.x, this.y);
    }
    
    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Le Singleton ne peut être cloné.");
    }
}
