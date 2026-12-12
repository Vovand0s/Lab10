public class University {
    private String name;
    private int employeeCount;
    private Faculty[] faculties;
    private Employee[] employees;

    public static void main(String[] args) {
        University university = new University();
        System.out.println("University model started.");
        System.out.println("Employee count: " + university.getEmployeeCount());
    }

    public int getEmployeeCount() {
        return this.employeeCount;
    }

    public Faculty[] getFaculties() {
        return faculties;
    }

    public boolean submitProjectAssignment(ResearchEmployee employee, Project project, int hours) {
        return false;
    }
}
