package Fig3;

public class MainFigure3 {
    public static void main(String[] args) {
        System.out.println("=== Figure 3: Company & Employee (Dependency Inversion) ===");

        Employee developer = new Developer();
        Employee designer = new Designer();

        Company techFirm = new Company(developer);
        Company designAgency = new Company(designer);

        techFirm.getEmployeeInfo();
        System.out.println();
        designAgency.getEmployeeInfo();
    }
}

