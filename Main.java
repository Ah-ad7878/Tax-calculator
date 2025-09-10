package pk.org.cas.taxcalculator;

public class Main {
    public static void main(String[] args) {
        System.out.println("---Tax Calculator---");
        Tax tax = new Tax();
        tax.input();
        tax.output();
    }
}
