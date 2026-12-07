
import java.util.List;
import java.util.Set;

public class ProjectStub implements ProjectBridge {

    private int projectCount = 0;
    private String lastProjectCode;
    private Set<String> registeredStudents = Set.of();

    @Override
    public String addProject(String name, String description,
                             int hours, String firstName,
                             String lastName, String email,
                             String phone, String organization) {

        if (hours <= 0) {
            return null;
        }

        projectCount++;
        lastProjectCode = "P" + projectCount;
        return lastProjectCode;
    }

    @Override
    public String getProjectStatus(String projectCode) {
        if (projectCode != null &&
                projectCode.equals(lastProjectCode)) {
            return "Under Review";
        }

        return null;
    }

    @Override
    public int getProjectCount() {
        return projectCount;
    }

    @Override
    public void prepareRegistrationScenario(
            String projectCode, String supervisor,
            List<String> studentIds) {

        registeredStudents = Set.of();
    }

    @Override
    public RegistrationResult registerProject(
            String projectCode, List<String> studentIds,
            String supervisor) {

        if (studentIds.get(0).equals(studentIds.get(1))) {
            return new RegistrationResult(
                    false, null, "DUPLICATE_STUDENT_ID");
        }

        registeredStudents = Set.copyOf(studentIds);

        return new RegistrationResult(
                true, "ACCESS101", null);
    }

    @Override
    public Set<String> getRegisteredStudents(String projectCode) {
        return registeredStudents;
    }
}
