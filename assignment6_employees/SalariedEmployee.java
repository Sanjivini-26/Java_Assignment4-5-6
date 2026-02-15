package assignment6_employees;

public class SalariedEmployee implements Payable {
    private String name;
    private double annualSalary;
    
    public SalariedEmployee(String name, double annualSalary) {
        this.name = name;
        this.annualSalary = annualSalary;
    }
    
    @Override
    public double calculatePay() {
        return annualSalary / 12;
    }
    
    public String getName() {
        return name;
    }
    
    public double getAnnualSalary() {
        return annualSalary;
    }
}
