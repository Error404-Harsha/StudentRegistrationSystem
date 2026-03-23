/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentSystem;

public class PaymentCheck extends RegistrationHandler {

    public void process(String name) {
        // Second step: verify payment
        System.out.println("PaymentCheck: Payment verified for " + name + ".");

        // Pass request to next handler
        if (nextHandler != null) {
            nextHandler.process(name);
        }
    }
}