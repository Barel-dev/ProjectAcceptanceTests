
import java.util.List;
import java.util.Set;

public interface ProjectBridge {

    String addProject(String name, String description,
                      int hours, String firstName,
                      String lastName, String email,
                      String phone, String organization);

    String getProjectStatus(String projectCode);

    int getProjectCount();

    void prepareRegistrationScenario(String projectCode,
                                     String supervisor,
                                     List<String> studentIds);

    RegistrationResult registerProject(String projectCode,
                                       List<String> studentIds,
                                       String supervisor);

    Set<String> getRegisteredStudents(String projectCode);

    record RegistrationResult(boolean success,
                              String accessCode,
                              String failureReason) {
    }
}
