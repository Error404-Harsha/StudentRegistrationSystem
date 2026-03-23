/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package StudentSystem;

public class RegistrationFacade {
    private CourseService courseService;
    private PaymentService paymentService;
    private NotificationService notificationService;

    // Chain of Responsibility
    private RegistrationHandler chain;

    public RegistrationFacade() {
        // Initialize subsystem services
        courseService = new CourseService();
        paymentService = new PaymentService();
        notificationService = new NotificationService();

        // Create chain handlers
        RegistrationHandler eligibility = new EligibilityCheck();
        RegistrationHandler payment = new PaymentCheck();
        RegistrationHandler confirm = new ConfirmationCheck();

        // Link the chain (Chain of Responsibility)
        eligibility.setNextHandler(payment);
        payment.setNextHandler(confirm);

        // Starting point of chain
        chain = eligibility;
    }

    public void registerStudent(String name) {
        System.out.println("Student Registration Started...");

        // Façade hides complexity of subsystem
        courseService.showCourses();

        System.out.println("\nProcessing registration:");

        // Chain processes request step by step
        chain.process(name);

        System.out.println("\nFinal Steps:");

        // Additional services handled by façade
        paymentService.makePayment();
        notificationService.sendNotification(name);
    }
}