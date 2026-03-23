/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentSystem;

public class EligibilityCheck extends RegistrationHandler {

    public void process(String name) {
        // First step: check eligibility
        System.out.println("EligibilityCheck: " + name + " is eligible.");

        // Pass request to next handler
        if (nextHandler != null) {
            nextHandler.process(name);
        }
    }
}