package salaries.management;

public class SalariesManagement {

    public static void main(String[] args) {
        SalariedEmployee salariedEmployee = new SalariedEmployee("Umar","Ali",1122,500);
        HourlyEmployee hourlyEmployee = new HourlyEmployee(20, "Abubakar", "Ali", 3322);
        CommissionEmployee  commissionEmployee = new CommissionEmployee(0.13, 40, "Zaid", "Abbasi", 2242);
        BasePlusCommissionEmployee basePlusCommissionEmployee = new BasePlusCommissionEmployee(300, 0.13 , 40 , "Moiz", "Qadeer", 6969);
        System.out.println(salariedEmployee +"\n\n" + hourlyEmployee +"\n\n" + commissionEmployee +"\n\n" + basePlusCommissionEmployee);
    
    Employee[] employee = new  Employee[4];
    employee[0] = salariedEmployee;
    employee[1] = hourlyEmployee;
    employee[2] = commissionEmployee;
    employee[3] = basePlusCommissionEmployee;
    
    for(Employee suksuk: employee){
        System.out.println(suksuk);
        System.out.println("\n");
    }
    for(int i = 0; i< employee.length; i++){
        System.out.printf("Employee %s is a %s \n\n",employee[i].getfName(), employee[i].getClass().getName());
    }
    }

}
