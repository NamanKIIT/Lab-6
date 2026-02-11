package General;

public class employee {
    int empid;
     String ename;

    public employee(int empid, String ename) {
        this.empid = empid;
        this.ename = ename;
    }

    public double earnings(double basic) {
        return basic + (0.8 * basic) + (0.15 * basic);
    }

    public int getEmpid() {
        return empid;
    }
}
