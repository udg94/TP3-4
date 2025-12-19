/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp3;

import java.time.LocalDate;

/**
 *
 * @author Sookan
 */
public class TP3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        // TODO code application logic here
        Livre book = new Livre("La maison vide",25 ,10, "978 2 7073 5674 1",752);
        System.out.println(book.toString());
        Magazine mag = new Magazine("Geo", 6.50 , 20, "0020 8245", "mensuel", LocalDate.of(2025, 8, 1));
        System.out.println(mag.toString());
        
        Manuel manu = new Manuel("Nouvelle grammaire du collège", 38, 31, "978 2 2104 4669 4", 512, "Français", "Collège");
        System.out.println(manu.toString());
        
        
        System.out.println(book.placerApres(manu));
        System.out.println(mag.placerApres(manu));
        
        
        Etablissement eta = new Etablissement("Efrei", 5, 5);
        eta.ajouter("les misearble", 10, 5, "098 1 2930 1284 3", 340);
        eta.ajouter("le triccot rigolo", 500, 1, "4859 4848", "hebdomaire",LocalDate.of(1907, 2, 1) );
        eta.ajouter("mecanique 5", 15, 3, "999 9 9999 9999 9", 360, "mecanique", "Master 2");
        
        System.out.println(eta.toString());
        
        System.out.println(eta.rechercher("098 1 2930 1284 3").toString());
        System.out.println(eta.rechercher("098"));
        System.out.println("_____________________________________");
        eta.lister();
        
        
        BonDepot depot = new BonDepot("06 44 44 53 54", 3);
        depot.addLignedepot(new LigneDepot(book.getNumero(),2));
        depot.addLignedepot(new LigneDepot(manu.getNumero(),2));
        eta.new_depot(depot);
        eta.versFichierDepots();
        System.out.println(depot.toString());
        
        eta = new Etablissement("Efrei", 5, 5);
        depot = new BonDepot("07 77 25 09 24", 1);
        depot.addLignedepot(new LigneDepot(mag.getNumero(),2));
        eta.new_depot(depot);
        
        System.out.println(eta.toString());
        
        
        System.out.println("_____________________________________");
        
        eta.depuisFichierDepots();
        System.out.println(eta.toString());
        System.out.println(eta.bondpots[0].versFichier());
        System.out.println(eta.bondpots[1].versFichier());
    }
    
}

