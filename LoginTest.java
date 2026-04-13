package user.st10480721.loginsystem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    private Login login;

    
    @BeforeEach
    public void setUp() {
        login = new Login();
    }

    @Test
    public void testCheckUserName() {
        
        assertTrue(login.checkUserName("kyl_1"), "Username 'kyl_1' should be valid");
        
     
        assertFalse(login.checkUserName("kyle_smith"), "Username should fail if longer than 5 chars");
        
        
        assertFalse(login.checkUserName("kyle1"), "Username should fail if no underscore exists");
    }

    @Test
    public void testCheckPasswordComplexity() {
       
        assertTrue(login.checkPasswordComplexity("Ch&sec@ke99!"), "Password should be valid");
        
        
        assertFalse(login.checkPasswordComplexity("password123!"), "Password should fail without a capital letter");
        
        
        assertFalse(login.checkPasswordComplexity("Ab1!"), "Password should fail if less than 8 characters");
    }

    @Test
    public void testCheckCellPhoneNumber() {
       
        assertTrue(login.checkCellPhoneNumber("+27831234567"), "Phone number should be valid");
        
       
        assertFalse(login.checkCellPhoneNumber("0831234567"), "Phone should fail without +27");
    }

    @Test
    public void testRegisterUserSuccess() {
        String expected = "User successfully registered!";
        String actual = login.registerUser("joh_1", "Test@1234", "+27831234567", "John", "Doe");
        assertEquals(expected, actual, "Registration should succeed with correct inputs");
    }

    @Test
    public void testLoginUser() {
        
        login.registerUser("joh_1", "Test@1234", "+27831234567", "John", "Doe");
        
       
        assertTrue(login.loginUser("joh_1", "Test@1234"), "Login should succeed with correct credentials");
        
        
        assertFalse(login.loginUser("joh_1", "WrongPass123!"), "Login should fail with wrong password");
    }
}