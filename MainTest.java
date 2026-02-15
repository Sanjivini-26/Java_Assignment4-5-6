import assignment4_shapes.*;
import assignment5_vehicles.*;
import assignment6_employees.*;

public class MainTest {
    
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("Assignment 4: Geometric Shape Hierarchy");
        System.out.println("======================================\n");
        testAssignment4();
        
        System.out.println("\n======================================");
        System.out.println("Assignment 5: Vehicle Start Behavior");
        System.out.println("======================================\n");
        testAssignment5();
        
        System.out.println("\n======================================");
        System.out.println("Assignment 6: Employee Compensation");
        System.out.println("======================================\n");
        testAssignment6();
    }
    
    private static void testAssignment4() {
        Circle circle = new Circle(5);
        System.out.println("Circle (radius = " + circle.getRadius() + "):");
        System.out.println("  Area: " + String.format("%.2f", circle.area()));
        System.out.println("  Perimeter: " + String.format("%.2f", circle.perimeter()));
        Rectangle rectangle = new Rectangle(4, 6);
        System.out.println("\nRectangle (length = " + rectangle.getLength() + ", width = " + rectangle.getWidth() + "):");
        System.out.println("  Area: " + String.format("%.2f", rectangle.area()));
        System.out.println("  Perimeter: " + String.format("%.2f", rectangle.perimeter()));
        Triangle triangle = new Triangle(3, 4, 5);
        System.out.println("\nTriangle (sides = " + triangle.getSide1() + ", " + triangle.getSide2() + ", " + triangle.getSide3() + "):");
        System.out.println("  Area: " + String.format("%.2f", triangle.area()));
        System.out.println("  Perimeter: " + String.format("%.2f", triangle.perimeter()));
    }
    
    private static void testAssignment5() {
        Vehicle vehicle = new Vehicle();
        System.out.print("Generic Vehicle: ");
        vehicle.start();
        Car car = new Car();
        System.out.print("Car: ");
        car.start();
        Bike bike = new Bike();
        System.out.print("Bike: ");
        bike.start();
        System.out.println("\nDemonstrating Polymorphism:");
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = vehicle;
        vehicles[1] = car;
        vehicles[2] = bike;
        
        for (int i = 0; i < vehicles.length; i++) {
            System.out.print("Vehicle " + (i + 1) + ": ");
            vehicles[i].start();
        }
    }
    
    private static void testAssignment6() {
        SalariedEmployee salariedEmp = new SalariedEmployee("Alice Johnson", 60000);
        System.out.println("Salaried Employee: " + salariedEmp.getName());
        System.out.println("  Annual Salary: $" + String.format("%.2f", salariedEmp.getAnnualSalary()));
        System.out.println("  Monthly Pay: $" + String.format("%.2f", salariedEmp.calculatePay()));
        ContractEmployee contractEmp = new ContractEmployee("Bob Smith", 25, 160);
        System.out.println("\nContract Employee: " + contractEmp.getName());
        System.out.println("  Hourly Rate: $" + String.format("%.2f", contractEmp.getHourlyRate()));
        System.out.println("  Hours Worked: " + contractEmp.getHoursWorked());
        System.out.println("  Total Pay: $" + String.format("%.2f", contractEmp.calculatePay()));
        System.out.println("\nDemonstrating Payable Interface:");
        Payable[] employees = new Payable[2];
        employees[0] = salariedEmp;
        employees[1] = contractEmp;
        
        for (int i = 0; i < employees.length; i++) {
            System.out.println("Employee " + (i + 1) + " Pay: $" + String.format("%.2f", employees[i].calculatePay()));
        }
    }
}
