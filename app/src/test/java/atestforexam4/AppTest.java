package atestforexam4;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
class AppTest {

    @Test
    void appInstanceTest() {
        App classUnderTest = new App();
        assertNotNull(classUnderTest, "App class should be instantiable!");
    }

    @Test
    void testFullRegistrationFlow() {
        RegistrationValidator validator = new RegistrationValidator();
        
        boolean success = validator.validate(
            "AlpEren",       
            "Kaya",         
            "alp@gmail.com", 
            "ruhi123",      
            "ruhi123"       
        );
        
        assertTrue(success, "if all the information is valid, the registration should succeed!");
    }

    @Test
    void testInvalidPasswordFlow() {
        RegistrationValidator validator = new RegistrationValidator();
        
        boolean failure = validator.validate(
            "Alp", "Kaya", "a@b.com", "123456", "999888"
        );
        
        assertFalse(failure, "if the passwords do not match it should fail!");
    }
}