package Fig3;

public class Designer implements Employee {

    @Override
    public String getEmployeeType() {
        return "UI/UX Designer";
    }

    @Override
    public void performDuties() {
        System.out.println("Designer: Creating intuitive user interfaces...");
    }
}


