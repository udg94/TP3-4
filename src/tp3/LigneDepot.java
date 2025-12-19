/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp3;

/**
 *
 * @author Sookan
 */
public class LigneDepot {
    private String num;
    private int quantité;
    
    
    public LigneDepot(String num, int quantité){
        this.num = num;
        this.quantité = quantité;
    }
    
    public String toString(){
        return num + ':' + quantité;
    }
    

}
