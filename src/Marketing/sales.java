package Marketing;
import General.employee;
import java.util.Scanner;

class sales extends employee {

    sales(int empid, String ename) {
        super(empid, ename);
    }

    double tallowance(double total) {
        return 0.05 * total;
    }
}


class salesDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the employee id and employee name");
        int id = sc.nextInt();
        String name = sc.next();

        System.out.println("Enter the basic salary");
        double basic = sc.nextDouble();

        sales s = new sales(id, name);

        double total = s.earnings(basic);
        System.out.println("The emp id of the employee is " + s.getEmpid());
        System.out.println("The total earning is " + total);
    }
}
