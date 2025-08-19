package srp;

public class Invoice {
    private int id;
    private String item;
    private double amount;

    public Invoice(int id, String item, double amount) {
        this.id = id;
        this.item = item;
        this.amount = amount;
    }

    public int getId() { return id; }
    public String getItem() { return item; }
    public double getAmount() { return amount; }
}
