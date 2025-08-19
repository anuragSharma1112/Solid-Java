package srp;

public class InvoicePrinter {
    public void printInvoice(Invoice invoice) {
        System.out.println("Invoice ID: " + invoice.getId());
        System.out.println("Item: " + invoice.getItem());
        System.out.println("Amount: $" + invoice.getAmount());
    }
}
