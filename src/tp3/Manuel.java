/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Sookan
 */
public class Manuel extends Livre{
    private String matiere;
    private String niveau_scolaire;
    
    public Manuel(String description, double prix_initial, int nbre_expemplaire, 
           String isbn, int nbre_page, String matiere, String niveau_scolaire){
       super(description, prix_initial, nbre_expemplaire, isbn, nbre_page);
       this.matiere = matiere;
       this.niveau_scolaire = niveau_scolaire;
   }
    
    @Override
    public String toString() {
        return super.toString() +" - " + matiere 
                + " - " + niveau_scolaire;
    }
}  
