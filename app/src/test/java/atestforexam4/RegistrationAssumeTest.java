package atestforexam4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import org.junit.jupiter.api.Test;

class RegistrationAssumeTest {

    RegistrationValidator validator = new RegistrationValidator();

    @Test
    void testOnlyIfNameIsNotEmpty() {
        String inputName = "Alp"; 

        assumeTrue(inputName != null && !inputName.isEmpty(), "skipped the test because name is empty.");

        boolean result = validator.validate(inputName, "Kaya", "a@b.com", "123456", "123456");
        assertTrue(result);
    }

    @Test
    void testOnlyOnMacOS() {
        String osName = System.getProperty("os.name").toLowerCase();
        
        assumeTrue(osName.contains("mac"), "This test only runs on macOS.");

        System.out.println("You are on macOS, running the test...");
        assertEquals(10, 5 + 5);
    }
}