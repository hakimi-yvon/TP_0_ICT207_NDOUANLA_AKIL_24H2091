package TP_0_ICT207_KAMGA_MUKAM_CHARLES_24G2128.Exo_diapo_22_24;

public class Point {
    double x,y;
    Point(double a,double b){
//        Constructeur avec parametre pour les valeurs entrées.
        x=a;
        y=b;
    }
//    Constructeur par defaut, avec la position au centre (0,0)
    Point(){
        x=0;
        y=0;
    }
//    Methode de deplaceemtn
    void deplcer(double dx, double dy){
        //la position actuele est incrementé de la valeur de deplacement
        x=x+dx;
        y=y+dy;
    }
}
