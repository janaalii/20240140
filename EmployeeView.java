public class EmployeeView{
    public void printEmployeeDetails(Employee e){
        System.out.println("Employee Details:");
        System.out.println("Employee Id:"+e.getId());
        System.out.println("Employee Name:"+e.getName());
        System.out.println("Employee Email:"+e.getEmail());
    }
}