public class Employee {
    private String id;
    private String name;
    private double basicSalary;

    public Employee(String id, String name, double basicSalary){
        if(id != null && !id.isEmpty()) this.id = id;
        this.name = name;
        if(basicSalary >= 0) this.basicSalary = basicSalary;
    }

    public double getBasicSalary(){
        return basicSalary;
    }

    public double income(){
        return basicSalary;
    }

    public String toString(){
        return id + " - " + name + " - " + income();
    }
}