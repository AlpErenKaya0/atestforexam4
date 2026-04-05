package atestforexam4;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class RegistrationTest {
    RegistrationValidator validator = new RegistrationValidator();

    @Test
    void testValidInput() {
        assertTrue(validator.validate("Alp", "Kaya", "alp@test.com", "123456", "123456"));
    }

    @Test
    void testInvalidName() {
        assertFalse(validator.validate("CemileEfendi", "Kaya", "c@test.com", "123456", "123456"));
        assertFalse(validator.validate("Alp123", "Kaya", "c@test.com", "123456", "123456"));
    }

    @Test
    void testPasswordMismatch() {
        assertFalse(validator.validate("Alp", "Kaya", "a@b.com", "123456", "999999"));
    }
}