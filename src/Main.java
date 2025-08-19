//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("=== SOLID Principle Demonstration ===");

        // SRP
        System.out.println("\n1. Single Responsibility Principle:");
        srp.Invoice invoice = new srp.Invoice(1, "Book", 500);
        srp.InvoicePrinter invoicePrinter = new srp.InvoicePrinter();
        invoicePrinter.printInvoice(invoice);

        // OCP
        System.out.println("\n2. Open-Closed Principle:");
        ocp.Discount discount = new ocp.NewYearDiscount();
        System.out.println("New Year Discounted Price: " + discount.applyDiscount(1000));
        ocp.Discount diwaliDiscount = new ocp.DiwaliDiscount();
        System.out.println("Diwali Discounted Price: " + diwaliDiscount.applyDiscount(1000));

        // LSP
        System.out.println("\n3. Liskov Substitution Principle:");
        lsp.Bird sparrow = new lsp.Sparrow();
        sparrow.fly();
        lsp.Bird crow = new lsp.Crow();
        crow.fly();

        // ISP
        System.out.println("\n4. Interface Segregation Principle:");
        isp.Printer printer = new isp.BasicPrinter();
        printer.print("Hello from ISP!");
        isp.MultiFunctionPrinter mfp = new isp.MultiFunctionPrinter();
        mfp.print("Multi-function printing");
        mfp.scan("Multi-function scanning");

        // DIP
        System.out.println("\n5. Dependency Inversion Principle:");
        dip.MessageService emailService = new dip.EmailService();
        dip.Notification notification = new dip.Notification(emailService);
        notification.send("Dependency Inversion Works!");
    }
}