/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clothingmanagementsystem;

/**
 *
 * @author RC_Student_lab
 */
public class Customer extends Person{
    private final int ItemsBought;
    
    public Customer(String Name, String ID) {
        super(Name, ID);
        this.ItemsBought = 0;
    }

    
    public void BuyItem(){
        int ItemBought = 0;
        ItemBought++;
    }
    public int getItemsBought(){
        return ItemsBought;
    }
    
    
}
