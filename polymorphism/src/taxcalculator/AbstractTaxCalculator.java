package taxcalculator;

public abstract class AbstractTaxCalculator {
    protected double getTaxableIncome(double income,double expense){
        return  income-expense;
    }
}
