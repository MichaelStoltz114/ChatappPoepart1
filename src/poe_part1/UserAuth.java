/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe_part1;

/**
 *
 * @author Intel Ultra
 */
public class UserAuth {
    
    //ENCAPSULATION
     String username;
     String password;
     String cellphone;
     String firstname;
     String lastname;
     
     //The CONSTRUCTOR to initialise user details
     public UserAuth(String username, String password, String cellphone, String firstname, String lastname){
         this.username = username;
         this.password = password;
         this.cellphone = cellphone;
         this.firstname = firstname;
         this.lastname = lastname;
     }
     
     //Getter methods access private data
     public String getFirstname() {
         return firstname;
     }
     
     public String getLastname() {
         return lastname;
     }
     
     public String getUsername() {
         return username;
     }
     
     public String getPassword() {
         return password;
     }
    
}
