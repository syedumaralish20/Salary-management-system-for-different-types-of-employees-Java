/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salaries.management;

/**
 *
 * @author Luxe Freight Inc
 */
public class SalariedEmployee extends Employee{
    private double weeklySalary;
    public SalariedEmployee(String fName, String lName, int SSN, double weeklySalary){
    super(fName, lName, SSN);
    this.weeklySalary = weeklySalary;
    }

    public void setWeeklySalary(double weeklySalary) {
        if(weeklySalary<0.0){
        throw new IllegalArgumentException("Weekly salary too low");
        }
        this.weeklySalary = weeklySalary;
    }

    public double getWeeklySalary() {
        return weeklySalary;
    }
    @Override
    public double earnings(){
    return getWeeklySalary();
    }
    @Override
    public String toString(){
    return super.toString() + " Weekly Salary: " + earnings(); 
    }
}
