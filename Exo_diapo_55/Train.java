//l'editeur met automatiqument cette ligne lorsque
// je cree des class dans les packages du meme package superieur(TP_0_...2128)
package TP_0_ICT207_KAMGA_MUKAM_CHARLES_24G2128.Exo_diapo_55;

public class Train extends Vehicule{
    @Override // on reutilise override pour fair une verification de l'homogeneité du code entre les classes
    public void seDeplacer(){
        System.out.println("Roulant sur les rails.");
    }
}
