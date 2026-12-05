public class CoffeeShop
{
    private int id;
    private String address;
    private Employee shopHead;
    private Employee[] employees;
    private int empFreePos;

    public CoffeeShop(int numOfEmployees) {
        if (numOfEmployees > 1 && numOfEmployees <= 10){
            employees = new Employee[numOfEmployees];
        } else {
            employees = new Employee[10];
        }
        empFreePos = numOfEmployees;
    }

    public boolean addEmployee(Employee emp) {
        for(int i = 0; i < employees.length; i++){
            // if(employees[i].getName() == emp.getName()){
            // System.out.println("This employee already works in the coffee shop");
            // continue;
            // }

            if(employees[i] == null){
                employees[i] = emp;
                empFreePos--;
                System.out.println("An employee has been added to the CoffeeShop!");
                return true;
            }
        }
        return false;
    }
    
    public boolean removeEmployee(String name){
        for(int i = 0; i < employees.length; i++){
            if(true){}
        }
        return false;
    }

    public int countEmployees() {
        int countOfEmployees = employees.length - empFreePos +1 ; // 1 is for the shop head
        return countOfEmployees;
    }

    public int countForUnionEmployees() {
        int countForUnionEmployees = 0;
        for(int i = 0; i < employees.length; i++){
            if(employees[i] != null){
                if(employees[i].isForUnion()){
                    countForUnionEmployees++;
                }
            }
        }
        return countForUnionEmployees;
    }

    public String toString() {
        String printInfo = "";
        printInfo = "Coffeeshop (Id=" + id + "," + "Address: " + address + ""; 
        String shopHead = "";
        return printInfo;
    }

    public void sortEmpSalaryAsc() {
        boolean swapsPerformed = true;
        while(swapsPerformed){
            swapsPerformed = false;    
            for (int i = 0; i < employees.length - 1; i++) {
                if(employees[i] != null && employees[i+1] != null){
                    if (employees[i].getMonthSalary() > employees[i + 1].getMonthSalary()) {
                        Employee temp = employees[i];
                        employees[i] = employees[i + 1];
                        employees[i + 1] = temp;
                        swapsPerformed = true;
                    }
                }
            }
        }

    }

    public void sortEmpSalaryDesc() {
        boolean swapsPerformed = true;
        while(swapsPerformed){
            swapsPerformed = false;    
            for (int i = 0; i < employees.length - 1; i++) {
                if(employees[i] != null && employees[i+1] != null){
                    if (employees[i].getMonthSalary() < employees[i + 1].getMonthSalary()) {
                        Employee temp = employees[i];
                        employees[i] = employees[i + 1];
                        employees[i + 1] = temp;
                        swapsPerformed = true;
                    }
                }
            }
        }
    }

    public void sortEmpSalaryAndUnionIndexAsc(){
        boolean swapsPerformed = true;
        while(swapsPerformed){
            swapsPerformed = false;    
            for (int i = 0; i < employees.length - 1; i++) {
                if(employees[i] != null && employees[i+1] != null){
                    if (employees[i].unionIndex() > employees[i + 1].unionIndex()) {
                        Employee temp = employees[i];
                        employees[i] = employees[i + 1];
                        employees[i + 1] = temp;
                        swapsPerformed = true;
                    }
                }
            }
        }
    } 
}