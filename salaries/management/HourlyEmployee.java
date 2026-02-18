/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salaries.management;

/**
 *
 * @author Luxe Freight Inc
 */
public class HourlyEmployee extends Employee {
    private double hours;

    public HourlyEmployee(double hours, String fName, String lName, int SSN) {
        super(fName, lName, SSN);
        this.hours = hours;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        if(hours<0.0){
        throw new IllegalArgumentException("Hours too low to be payed");
        }
        this.hours = hours;
    }

    @Override
    public double earnings() {
      return getHours()*10;
    }
    @Override
    public String toString(){
    return super.toString() + " Hours worked: " + getHours() + "Salary: " + earnings();
    }
}
