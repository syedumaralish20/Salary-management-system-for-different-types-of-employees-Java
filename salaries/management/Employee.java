
package salaries.management;


public abstract class Employee {
    private String fName;
    private String lName;
    private int SSN;

    public Employee(String fName, String lName, int SSN) {
        this.fName = fName;
        this.lName = lName;
        this.SSN = SSN;
    }

    public String getfName() {
        return fName;
    }

    public String getlName() {
        return lName;
    }

    public int getSSN() {
        return SSN;
    }
    @Override
    public String toString(){
    return "First Name: " + getfName() + "Last Name: " + getlName() + "SSN: " + getSSN();
    }
    public abstract double earnings();
}
