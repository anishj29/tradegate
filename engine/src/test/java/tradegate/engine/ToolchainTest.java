package tradegate.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Checks the build setup only. Delete once the engine has real tests. */
class ToolchainTest {

    @Test
    void runsOnJava21() {
        assertEquals(21, Runtime.version().feature());
    }
}
