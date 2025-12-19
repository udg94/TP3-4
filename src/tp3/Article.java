/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;



public abstract class Article {
    protected String description;
    protected double prix_initial;
    protected int nbre_exemplaire;
    
    public Article(String description, double prix_initial, int nbre_expemplaire){
        this.description = description;
        this.prix_initial = prix_initial;
        this.nbre_exemplaire = nbre_expemplaire;
    }
    
    public abstract String getNumero();
    
    @Override
    public String toString() {
    return description + " - " 
         + prix_initial + " - " 
         + nbre_exemplaire;
    }
    
    public boolean placerApres(Article article){
        return this.getNumero().compareTo(article.getNumero())>0;
    }
    
    public void ajouter(int quantite){
        this.nbre_exemplaire+=quantite;
    }
    
    public void retirer(int quantite){
        this.nbre_exemplaire-=quantite;
    }
}
