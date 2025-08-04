public class Employee {
    private String employeeName;
    private String employeeDesignation ;
    private int employeeSalary ;
    private String employeeDOB ;
    private String employeeAddress ;

    public void setEmployeeName(String employeeName){
        employeeName = employeeName;
    }
    public String getEmployeeName(){
        return employeeName;
    }

    public String getEmployeeDesignation() {
        return employeeDesignation;
    }

    public void setEmployeeDesignation(String employeeDesignation) {
        this.employeeDesignation = employeeDesignation;
    }

    public int getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(int employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public String getEmployeeDOB() {
        return employeeDOB;
    }

    public void setEmployeeDOB(String employeeDOB) {
        this.employeeDOB = employeeDOB;
    }

    public String getEmployeeAddress() {
        return employeeAddress;
    }

    public void setEmployeeAddress(String employeeAddress) {
        this.employeeAddress = employeeAddress;
    }
    public void printEmployeeNameNoOfTimes(int numberOfTimes) {
//        int n = 5;
//
//        while(n <= numberOfTimes){
//            System.out.println(employeeName);
//            n++;
//        }
//        for(int n=1; n<= numberOfTimes; n++){
//            System.out.println(employeeName);
//        }
        int n=1;
        do{
            System.out.println(employeeName);
            n++;
        }
        while (n <= numberOfTimes);
    }
    public void displayEmployeeDetails(){
        System.out.println("Name: "+ employeeName);
        System.out.println("Designation: "+employeeDesignation);
        System.out.println("Salary: "+employeeSalary);
        System.out.println("Date of Birth: "+employeeDOB);
        System.out.println("Address: "+employeeAddress);

    }
}
