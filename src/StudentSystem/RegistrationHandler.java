/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StudentSystem;

// Abstract handler (base class for chain)
public abstract class RegistrationHandler {
    protected RegistrationHandler nextHandler;

    // Set next handler in chain
    public void setNextHandler(RegistrationHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    // Abstract method to process request
    public abstract void process(String name);
}