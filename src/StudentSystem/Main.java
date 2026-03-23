/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentSystem;

public class Main {
    public static void main(String[] args) {
        // Create facade object (single entry point)
        RegistrationFacade facade = new RegistrationFacade();

        // Call one method to start full process
        facade.registerStudent("John");
    }
}