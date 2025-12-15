package taxcalculator;

public class TaxReport {
    private TaxCalculator taxCalculator;

    public  TaxReport(){
        taxCalculator = new TaxCalculator(20_000);

    }
    public void show(){
        double tax = taxCalculator.calculateTax();
        System.out.println(tax);
    }
}
