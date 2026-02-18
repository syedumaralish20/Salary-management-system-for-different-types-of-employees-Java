/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package salaries.management;

/**
 *
 * @author Luxe Freight Inc
 */

public class CommissionEmployee extends Employee{
    private double commissionRate;
    private double grossSales;

    public CommissionEmployee(double commissionRate, double grossSales, String fName, String lName, int SSN) {
        super(fName, lName, SSN);
        this.commissionRate = commissionRate;
        this.grossSales = grossSales;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(double commissionRate) {
                if(commissionRate<0.0){
        throw new IllegalArgumentException("Commission Rate too low");
        }
        this.commissionRate = commissionRate;
    }

    public double getGrossSales() {
        return grossSales;
    }

    public void setGrossSales(double grossSales) {
        this.grossSales = grossSales;
              if(grossSales<0.0){
        throw new IllegalArgumentException("Sales too low to be paid");
        }
    }

    @Override
    public double earnings() {
        return getGrossSales()*getCommissionRate();
    }
        @Override
    public String toString(){
    return super.toString() + " Gross Sales: " + getGrossSales() + "Commission: " + getCommissionRate()+ "Salary: " + earnings();
    }
}

class BasePlusCommissionEmployee extends CommissionEmployee{
 private double baseSalary;

    public BasePlusCommissionEmployee(double baseSalary, double commissionRate, double grossSales, String fName, String lName, int SSN) {
        super(commissionRate, grossSales, fName, lName, SSN);
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
         if(baseSalary<0.0){
        throw new IllegalArgumentException("Base salary too low");}
        this.baseSalary = baseSalary;
    }
    @Override
    public double earnings() {
        double earned;
        if(super.getGrossSales()>40){
        earned = ((super.getGrossSales()-40.0)*1.5 + super.earnings());
        }
        else{
        earned= super.earnings();
        }
        return earned;
    }
         @Override
    public String toString(){
    return super.toString() + "Base Salary: "+ getBaseSalary()+ "total Salary: " + earnings();
    }
 
  
    
    

}