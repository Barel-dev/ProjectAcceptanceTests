
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class RegisterProjectTest {

    private ProjectBridge bridge;

    private final String projectCode = "P100";
    private final String supervisor = "Dani";
    private final String studentA = "123456782";
    private final String studentB = "234567899";

    @BeforeEach
    void setUp() {
        bridge = BridgeFactory.create();

        bridge.prepareRegistrationScenario(
                projectCode,
                supervisor,
                List.of(studentA, studentB)
        );
    }

    @Test
    void testValidRegistration() {
        ProjectBridge.RegistrationResult result =
                bridge.registerProject(
                        projectCode,
                        List.of(studentA, studentB),
                        supervisor
                );

        assertTrue(result.success());
        assertNotNull(result.accessCode());
        assertFalse(result.accessCode().isBlank());

        assertEquals(
                Set.of(studentA, studentB),
                bridge.getRegisteredStudents(projectCode)
        );
    }

    @Test
    void testDuplicateStudentRegistration() {
        ProjectBridge.RegistrationResult result =
                bridge.registerProject(
                        projectCode,
                        List.of(studentA, studentA),
                        supervisor
                );

        assertFalse(result.success());
        assertNull(result.accessCode());
        assertEquals("DUPLICATE_STUDENT_ID",
                     result.failureReason());

        assertTrue(
                bridge.getRegisteredStudents(projectCode).isEmpty()
        );
    }
}
