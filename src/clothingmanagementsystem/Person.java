/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clothingmanagementsystem;

/**
 *
 * @author RC_Student_lab
 */
public class Person {
    private final String Name;
    private final String ID;
   
    
    public Person(String Name, String ID){
        this.Name = Name;
        this.ID = ID;
    }
    public String getName(){
        return Name;
    }
    public String getID(){
        return ID;
    }
}
