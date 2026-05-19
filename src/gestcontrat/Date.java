package gestcontrat;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class Date {
    private int jour;
    private int mois;
    private int annee;
    
    public Date() {
}
    public Date(int jour, int mois , int anne){
        this.jour= jour;
        this.mois= mois;
        this.annee= annee;
}
    public void setjour(int jour){
        this.jour= jour;
    }
    public int getjour(){
        return jour;
    }
    public void setmois(int mois){
        this.mois= mois;
    }
    public int getmois(){
        return mois;
    }
    public void setannee(int annee){
        this.annee= annee;
    }
    public int getannee(){
        return annee;
    }
    public void voirdate(){
        
        System.out.println("le jour est"+getjour());
        System.out.println("le mois est"+getmois());
        System.out.println("l'annee est"+getannee());
    }
  public static void main(String[]args) {
      System.out.println("pour la première date R1");
      Date D1= new Date(3, 10, 2026);
      D1.voirdate();
      System.out.println("pour la première date R2");
      Date D2= new Date(9, 12, 2012);
      D2.voirdate();
  }
}
