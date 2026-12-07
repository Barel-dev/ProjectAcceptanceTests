
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AddProjectTest {

    private ProjectBridge bridge;

    @BeforeEach
    void setUp() {
        bridge = BridgeFactory.create();
    }

    @Test
    void testAddValidProject() {
        int countBefore = bridge.getProjectCount();

        String code = bridge.addProject(
                "Library System",
                "Library management system",
                100,
                "David",
                "Cohen",
                "david@example.com",
                "0501234567",
                "Sapir"
        );

        assertNotNull(code);
        assertFalse(code.isBlank());
        assertNotNull(bridge.getProjectStatus(code));
        assertEquals(countBefore + 1, bridge.getProjectCount());
    }

    @Test
    void testAddProjectWithInvalidHours() {
        int countBefore = bridge.getProjectCount();

        for (int hours : new int[]{-10, 0}) {
            String code = bridge.addProject(
                    "Library System",
                    "Library management system",
                    hours,
                    "David",
                    "Cohen",
                    "david@example.com",
                    "0501234567",
                    "Sapir"
            );

            assertNull(code);
            assertEquals(countBefore, bridge.getProjectCount());
        }
    }
}
