package gestcontrat;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class Adherent {
    private int numAd;
    private String adressAd;
    private int telAd;
    private String raison;
  
    static final int max2 = 200;
 
public Adherent () {
    
}
public Adherent(int numAd, String adressAd, int telAd, String raison){
    this.numAd= numAd;
    this.adressAd= adressAd;
    this.telAd= telAd;
    this.raison= raison;
}
public void setnumAd(int numAd){
    this.numAd= numAd;
}
public int getnumAd(){
    return numAd;
}
public void setadresssAd(String adressAd){
    this.adressAd= adressAd;
}
public String getadressAd(){
    return adressAd;
}
public void settelAd(int telAd){
    this.telAd= telAd;
}
public int gettelAd(){
    return telAd;
} 
public void setraison(String raison){
    this.raison= raison;
}
public String getraison(){
    return raison;
} 
public void afficgeadherent(){
    System.out.println("le numéro de l'adherent est" +getnumAd());
    System.out.println("l'adresse de l'adherent est" +getadressAd());
    System.out.println("le telephone de l'adherent est" +gettelAd());
    System.out.println("la raison sociale de l'adherent est" +getraison());
}
public static void main(String[]args){
    System.out.println("pour le premier adhérent P1");
    Adherent V1= new Adherent( 2, "xgooet",8900,"gjid");
    V1.afficgeadherent();
    System.out.println("pour le deuxième adhérent P2");
    Adherent V2= new Adherent(7, "F3TD", 8090,"H45TQ");
    V2.afficgeadherent();
}
}
    

