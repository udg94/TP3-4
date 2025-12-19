/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

import java.time.LocalDate;

/**
 *
 * @author Sookan
 */
public class BonDepot {
    private static int compteur = 1;
    private String phone;
    private LocalDate date_emission;
    private int nb_ligne;
    private LigneDepot[] lignes;
    private int id;
    
    public BonDepot(String telephone, int maxArticles){
        this.id = compteur++;
        this.phone = telephone;
        this.date_emission = LocalDate.now();
        this.nb_ligne = 0;
        this.lignes = new LigneDepot[maxArticles];
        
    }
    
        public BonDepot(String telephone, int maxArticles, LocalDate date_emission){
        this.id = compteur++;
        this.phone = telephone;
        this.date_emission = LocalDate.now();
        this.nb_ligne = 0;
        this.lignes = new LigneDepot[maxArticles];
        
    }
    
    public String versFichier(){
        String string = "";
        string += this.id+"\n";
        string += this.phone+":"+this.date_emission+":"+this.nb_ligne+"\n";
        for(int i=0;i<this.nb_ligne;i++){
            string += lignes[i].toString()+"\n";
        }
        return string;
                
    }
    
    public void addLignedepot(LigneDepot ligne){
        this.lignes[nb_ligne]=ligne;
        this.nb_ligne++;
    }
}
