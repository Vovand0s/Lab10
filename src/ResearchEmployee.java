import java.util.Map;

public class ResearchEmployee extends Employee {
    private String researchArea;
    private Department[] departments;
    private Map<Project, Integer> projectHours;
    private Course[] courses;

    public void assignProject(Project project, int hours) {
        // UML skeleton.
    }

    public boolean isLecturer() {
        return false;
    }

    public void assignDepartment(Department department) {
        // UML skeleton.
    }

    public Course[] getCourses() {
        return courses;
    }

    public boolean canAssignProject(Project project, int hours) {
        return false;
    }
}
