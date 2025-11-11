package Fig3;

public class Developer implements Employee {

    @Override
    public String getEmployeeType() {
        return "Software Developer";
    }

    @Override
    public void performDuties() {
        System.out.println("Developer: Writing clean and efficient code...");
    }
}


