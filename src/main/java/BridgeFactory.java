
public class BridgeFactory {

    public static ProjectBridge create() {

        String type = System.getProperty("bridge", "stub");

        if ("stub".equals(type)) {
            return new ProjectStub();
        }

        throw new IllegalArgumentException(type);
    }
}
