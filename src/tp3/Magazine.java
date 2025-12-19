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
public class Magazine extends Article{
    private String issn;
    private String periodicité;
    private LocalDate date_de_publication;
    
    
    public Magazine(String description, double prix_initial, int nbre_expemplaire, 
        String issn, String periodicité, LocalDate date_de_publication){
    super(description, prix_initial, nbre_expemplaire);
    this.issn = issn;
    this.periodicité =  periodicité;
    this.date_de_publication = date_de_publication;
   }
    
    
   @Override
   public String getNumero(){
       return this.issn;
   }
   
       @Override
    public String toString() {
        return super.toString() + " - " 
                + issn + " - " 
                + periodicité + " - " 
                + date_de_publication;
    }
}
