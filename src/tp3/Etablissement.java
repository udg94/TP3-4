/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

import java.time.LocalDate;
import java.util.Arrays;
import java.nio.file.*;
import java.util.List;
/**
 *
 * @author Sookan
 */
public class Etablissement {
    private String name;
    public BonDepot[] bondpots;
    private Article[] articles;
    private int nb_article = 0;
    private int nb_bondpots = 0;
    
    public Etablissement(String name, int max_bon_depot, int max_article){
        this.name = name;
        this.bondpots = new BonDepot[max_bon_depot];
        this.articles = new Article[max_bon_depot];
    }
    
    @Override
    public String toString() {
        return this.name + '-' + Arrays.toString(this.bondpots) +"-" + Arrays.toString(this.articles);
    }
    
    public void ajouter(String description, double prix_initial, int nbre_expemplaire, String isbn, int nbre_page){
        articles[nb_article] = new Livre(description, prix_initial, nbre_expemplaire, isbn, nbre_page);
        this.nb_article++;
    }
 
    public void ajouter(String description, double prix_initial, int nbre_expemplaire, String issn, String periodicité, LocalDate date_de_publication){
        articles[nb_article] = new Magazine(description, prix_initial, nbre_expemplaire, issn, periodicité, date_de_publication);
        this.nb_article++;
    }

    public void ajouter(String description, double prix_initial, int nbre_expemplaire, String isbn, int nbre_page, String matiere, String niveau_scolaire){
        articles[nb_article] = new Manuel(description, prix_initial, nbre_expemplaire, isbn, nbre_page, matiere, niveau_scolaire);
        this.nb_article++;
    }
    
    public Article rechercher(String num){
        for(int i = 0; i<this.nb_article; i++){
            if(this.articles[i].getNumero().equals(num)){
                return this.articles[i];
            }
        }
        return null;
    }
    private void trie(){
        for(int i = 0; i<this.nb_article; i++){
            Article article_min = this.articles[i];
            for(int j = i+1; j<this.nb_article; j++){
                if(article_min.nbre_exemplaire>this.articles[j].nbre_exemplaire){
                    article_min = this.articles[j];
                    this.articles[j]=this.articles[i];
                    this.articles[i]=article_min;
                }
            }
        }
    }
    
    
    public void lister(){
        this.trie();
        for(int i = 0; i<this.nb_article; i++){
            System.out.println(this.articles[i].toString());
        }
    }
    
    public void versFichierDepots()throws Exception{
        versFichierDepots(this.name);
    }
    public void versFichierDepots(String name)throws Exception {
        String string = "";
        for(int i = 0; i<this.nb_bondpots;i++){
            string += this.bondpots[i].versFichier();
        }
        Files.write(Paths.get(name+"Bondepots.txt"), string.getBytes());
    }
    
    public void depuisFichierDepots()throws Exception {
    List<String> lignes = Files.readAllLines(Paths.get(this.name+"Bondepots.txt"));
    int nb_ligne = lignes.size();
    int cur_ligne = 1;
    BonDepot depot;
    while(cur_ligne<nb_ligne){
        String[] parties = lignes.get(cur_ligne++).split(":");
        int nb_ligne_depot = Integer.parseInt(parties[2]);
        depot = new BonDepot(parties[0],nb_ligne_depot,LocalDate.parse(parties[1]));
        for(int i=0; i<nb_ligne_depot;i++){
           parties = lignes.get(cur_ligne++).split(":");
           depot.addLignedepot(new LigneDepot(parties[0],Integer.parseInt(parties[1])));
        }
        this.new_depot(depot);
        cur_ligne++;
    }
    }
    
    public void new_depot(BonDepot depot){
        this.bondpots[this.nb_bondpots] = depot;
        this.nb_bondpots++;
    }
    

}
