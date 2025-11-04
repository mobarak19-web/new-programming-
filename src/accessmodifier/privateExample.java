/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package accessmodifier;


public class privateExample {
  private int roll = 17;
  
  private void display(){
      System.out.println (" Roll :" + roll);
      
      
  }
  public void accessPrivateInside() {
       display();
       
    }
    
}
