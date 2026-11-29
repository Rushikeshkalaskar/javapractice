import java.util.*;
import java.util.stream.*;
class employee {
    private int empid;
    private String name;
    private int salary;

    employee(int empid, String name, int salary) {
        this.empid = empid;
        this.name = name;
        this.salary = salary;
    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        this.empid = empid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
	
	public String toString(){
		return "Id: "+getEmpid()+", Name: "+getName()+", Salary: "+getSalary()+"\n";
	}
	
}

class ass9{
public static void main(String[]args){
		List<employee> list=new ArrayList<>();
		list.add(new employee(101, "Amit", 45000));
        list.add(new employee(102, "Rahul", 30000));
        list.add(new employee(103, "Sneha", 60000));
        list.add(new employee(104, "Priya", 40000));
		
		
		List<employee> list2=list.stream().sorted(Comparator.comparing(emp -> emp.getSalary())).collect(Collectors.toList());
		System.out.println(list2);
}
}