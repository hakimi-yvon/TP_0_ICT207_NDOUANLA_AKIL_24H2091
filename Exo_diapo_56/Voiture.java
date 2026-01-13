//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_NDOUANLA_AKIL_24H2091.Exo_diapo_56;

public class Voiture {
    protected String nom;
    protected int puissance;

    public Voiture(String nom, int puissance){
        this.nom = nom;
        this.puissance = puissance;
    }
    public void afficher(){
        System.out.printf("Voiture : %s (%d CV)",nom, puissance);
    }
}
