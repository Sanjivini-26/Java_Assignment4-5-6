package assignment6_employees;

public class ContractEmployee implements Payable {
    private String name;
    private double hourlyRate;
    private double hoursWorked;
    
    public ContractEmployee(String name, double hourlyRate, double hoursWorked) {
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    
    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
    
    public String getName() {
        return name;
    }
    
    public double getHourlyRate() {
        return hourlyRate;
    }
    
    public double getHoursWorked() {
        return hoursWorked;
    }
}
