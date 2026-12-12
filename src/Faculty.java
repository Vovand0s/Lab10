public class Faculty {
    private String name;
    private Department[] departments;
    private Employee dean;

    public void setDean(Employee employee) {
        this.dean = employee;
    }
}