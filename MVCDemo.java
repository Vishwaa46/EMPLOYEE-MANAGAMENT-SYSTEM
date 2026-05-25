public class MVCDemo {

    public static void main(String[] args) {

        Employee model = new Employee();

        model.setEmpId(101);
        model.setEmpName("Vishwa");

        EmployeeView view = new EmployeeView();

        EmployeeController controller =
                new EmployeeController(model, view);

        controller.updateView();
    }
}