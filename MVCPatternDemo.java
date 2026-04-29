public class MVCPatternDemo{
    public static void main(String[]args){
        Employee em = new Employee(1,"harankash","7rnk4@gmail.com");
        EmployeeView vw = new EmployeeView();
        EmployeeController control = new EmployeeController(em,vw);
        control.view();
        control.setEmployeeName("7rnk4");
        control.view();
    }
}