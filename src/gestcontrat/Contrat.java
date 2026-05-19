package gestcontrat;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class Contrat {
    private int numcon;
    private String nomrespocon;
    private int duree;
    private double tarif;
    private int numadcon;
    
    public Contrat() {
       
    }
    public Contrat(int numcon, String nomrespocon,int duree, double tarif, int numAd){
        this.numcon= numcon;
        this.nomrespocon= nomrespocon;
        this.duree= duree;
        this.tarif= tarif;
        this.numadcon= numAd;
    }
    public void setnumcon(int numcon){
        this.numcon= numcon;
    }
    public int getnumcon(){
        return numcon;
    }
    public void setnomrespocon(String nomrespocon){
        this.nomrespocon= nomrespocon;
    }
    public String getnomrespocon(){
        return nomrespocon;
    }
    public void settarif(double tarif){
        this.tarif= tarif;
    }
    public double gettarif(){
        return tarif;
    }
    public void setduree(int duree){
        this.duree= duree;
    }
    public int getduree(){
        return duree;
    }
    public void setnumadcon(int numadcon){
        this.numadcon= numadcon;
    }
    public int getnumadcon(){
        return numadcon;
    }
    
    public void montrecontrat(){
    System.out.println(" le numéro du contrat est:"+getnumcon());
    System.out.println("le nom de responsable est:"+getnomrespocon());
    System.out.println("le tarif est:"+gettarif());
    System.out.println("la durée est:"+getduree());
    System.out.println("le numéro de l'adhérent du contrat est:"+getnumadcon());
  }
   public static void main(String[]args){
       System.out.println("pour le premier contrat K1");
       Contrat C1= new Contrat (29,"tchamdjo",120,1000000,35);
       C1.montrecontrat();
       System.out.println("pour le second contrat K2");
       //Contrat C2= new Contrat ("49","bienvenu","299.13","10","59");
       //C2.montrecontrat();
   }
}
