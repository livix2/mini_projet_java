package gestcontrat;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import gestcontrat.Contrat;
import gestcontrat.Adherent;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class Gestcontrat {
   Scanner x = new Scanner(System.in);
   static final int max1= 200;
   static final int max2= 100;
   private Contrat[] tabContrat= new Contrat[max1];
    private Adherent[] tabAdherent= new Adherent[max2];
    
    private int nbcontrat= 0;
    private int nbadherent= 0;
    
     public boolean verifContrat(int N){
     boolean trouve= false;
       int i= 0;
       do {
         if(tabContrat[i].getnumcon()== N)  {
             trouve = true;
         }
           i++;
             i++;
       }while (i<nbcontrat && trouve==false);
               return trouve;
     }
   
   public boolean verifAdherent(int N){
       boolean trouve= false;
       int i= 0;
       do {
           if(tabAdherent[i].getnumAd()== N){
               trouve= true;
           }
           i++;
       }while(i<nbadherent && trouve ==false);
       return trouve;
   }
   public void enrgContrat(int N){
       
      for(int i=0; i<=N; i++){
          tabContrat[i]= new Contrat();
      System.out.println("Contrat N"+i );
      do{
          System.out.println("Entrez le numéro du contrat : ");
          tabContrat[i].setnumcon(x.nextInt());
        }while(verifContrat(tabContrat[i].getnumcon())== true);
      System.out.println("Entrez le nom du responsable : ");
      tabContrat[i].setnomrespocon(x.next());
      System.out.println("Entrez la duree du contrat: ");
      tabContrat[i].setduree(x.nextInt());
      System.out.println("Entrez le tarif: ");
      tabContrat[i].settarif(x.nextDouble());
       System.out.println("Entrez le numero de l''adherent: ");
       tabContrat[i].setnumadcon(x.nextInt());
       
       nbcontrat += 1;
       System.out.println("Contrat crée");
       
      }
      System.out.println("");
   }
   
   public void enreAd(int N){
       for(int i=0; i<=N; i++){
           tabAdherent[nbadherent]= new Adherent();
           System.out.println("Adherent N" +i);
           do {
               System.out.print("Entrez le numéro de l'adherent :");
               tabAdherent[i].setnumAd(x.nextInt());
           }while(verifAdherent(tabAdherent[i].getnumAd())== true);
             
           System.out.println("Entrez la raison sociale : ");
           tabAdherent[i].setraison(x.next());
           System.out.println("Entrez l'adresse : ");
           tabAdherent[i].setadresssAd(x.next());
           System.out.println("Entrez le numéro de téléphone : ");
           tabAdherent[i].settelAd(x.nextInt());
           
           nbadherent += 1;
           System.out.println("Adherent enregistré");
          
      }
       System.out.println("");
       
    }
    public void afficheContratAdh(int numadcon){
        if(verifAdherent(numadcon) == false){
            System.out.println("Adherent n'existe pas " +numadcon+" : ");
            boolean trouve = false;
            for(int i=0; i< nbcontrat; i++){
                if(tabContrat[i].getnumadcon()== numadcon){
                    trouve = true;
                }
            }
            if(!trouve){
                System.out.println("Aucun contrat existant");
            }
        }
    }
     public void afficheContratTarif(){
           int i= 0;
           double max = tabContrat[0].gettarif();
           double min = tabContrat[0].gettarif();
           
           for(i = 1; i<nbcontrat; i++){
               if(tabContrat[i].gettarif() < min) {
                   min = tabContrat[i].gettarif();
               }
             if(tabContrat[i].gettarif() > max) {
                 max = tabContrat[i].gettarif();
             }
           }
           
           System.out.println("le plus grand tarif est " +max);
           System.out.println("le plus petit tarif est " +min);
           
        }
     public double montant(int numadcon){
         double mont= 0;
         for(int i= 0; i<nbcontrat; i++){
             if(tabContrat[i].getnumadcon()== numadcon){
                 mont += tabContrat[i].gettarif();
             }
         }
         return mont;
     }
     public static void main(String[] args){
         
     }
}

   