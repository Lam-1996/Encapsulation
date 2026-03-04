//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Programmer p = new Programmer();

        p.setName("Geek");
        p.setSalary(1000);

        System.out.println("Name => " + p.getName());
        System.out.println("Salary => " + p.getSalary());
    }
}