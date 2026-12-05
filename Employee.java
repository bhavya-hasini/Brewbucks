public class Employee
{
    private String name;
    private int yearStarted;
    private boolean isPermanent;
    private double monthSalary;

    public Employee(String name, int yearStarted, boolean isPermanent, double monthSalary){
        if(name != "" || name != " "){
            this.name = name;
        } else {
            this.name = "unknown";
        }

        if(yearStarted > 2000){
            this.yearStarted = yearStarted;
        } else{
            this.yearStarted = 2026;
        }
        this.isPermanent = isPermanent;
        
        if(monthSalary >= 700){
            this.monthSalary = monthSalary;
        }
    }
    
    public String getName(){
        return this.name;
    }
    
    public double getMonthSalary(){
        return this.monthSalary;
    }

    public boolean isForUnion(){
        if(yearStarted <= 2023 && isPermanent || monthSalary > 1000 && isPermanent){
            return true;
        }
        return false;
    }
    
    public int unionIndex(){
        if(yearStarted <= 2023 && monthSalary > 1000){
            return 2;
        } else if (yearStarted <= 2023 || monthSalary > 1000) {
            return 1;
        } 
        return 0;
    }
    
    public String toString(){
        String permanentOrNot = "";
        if(isPermanent){
            permanentOrNot = "permanent";
        } else {
            permanentOrNot = "non-permanent";
        }
        String printInfo = "";
        printInfo = "The name of the employee is " + name + " (" + yearStarted + ") " + monthSalary + " EUR ("+ permanentOrNot +")";
        return printInfo;
    }
}