import entities.Employee;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Employee employee = new Employee();
        double porcentage;

        System.out.println("Name: ");
        employee.name = sc.nextLine();
        System.out.println("Gross salary: ");
        employee.GrossSalary = sc.nextDouble();
        System.out.println("Tax: ");
        employee.tax = sc.nextDouble();

        System.out.println();
        System.out.println("Employee: " + employee);

        System.out.println();
        System.out.println("witch percentage to increase salary? ");
        porcentage = sc.nextDouble();
        employee.IncreaseSalary(porcentage);

        System.out.println("Update data: " + employee);
    }
}