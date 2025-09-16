package entities;

public class Employee {

    public String name;
    public double GrossSalary;
    public double tax;

    public double NetSalary(){
        return GrossSalary - tax;
    }

    public void IncreaseSalary(double porcentage) {
        GrossSalary += GrossSalary * (porcentage / 100);
    }

    public String toString(){
        return name + ", $ " + NetSalary();
    }
}
