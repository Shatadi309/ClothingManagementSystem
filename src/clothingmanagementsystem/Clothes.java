/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clothingmanagementsystem;

/**
 *
 * @author RC_Student_lab
 */
public class Clothes {
    private String Code;
    private String Type;
    private String Size;
    private double Prize;
    boolean sold;
    private Iterable<Clothes> Clothes;
    
    
    public Clothes(String Code, String Type, String Size, double Prize){
        this.Code = Code;
        this.Type = Type;
        this.Size = Size;
        this.Prize = Prize;
        this.sold = false;    
    }

       
    public String getCode(){
        return Code;
    }
    public String getType(){
        return Type;
    }
    public String getSize(){
        return Size;
    }
    public double getPrize(){
        return Prize;
    }
    public boolean getSold(){
        return sold;
    }
    
    public void Sell(){
        sold = true;
    }

    boolean sold() {
        
        return false;
        
    }
    


    public int countSoldItems() {
        int soldCount = 0;
        
        for (Clothes item : this.Clothes) {
            // Use the 'sold()' method of each individual Clothes object
            if (item.sold()) {
                soldCount++;
            }
        }
        return soldCount; // Return the total count
    }

    
}
    

   

