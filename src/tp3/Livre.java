/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Sookan
 */
public class Livre extends Article{
    protected String isbn;
    protected int nbre_page;


    public Livre(String description, double prix_initial, int nbre_expemplaire, 
           String isbn, int nbre_page){
       super(description, prix_initial, nbre_expemplaire);
       this.isbn = isbn;
       this.nbre_page =  nbre_page;
    }

    @Override
    public String getNumero(){
        return this.isbn;
    }

    @Override
    public String toString() {
        return super.toString() + " - " + isbn 
                + " - " + nbre_page;
    }
}

