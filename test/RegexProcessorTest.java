import RegexProcessor.RegexProcessor;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertTrue;

class RegexProcessorTest {

    @Test
    public void isPhoneNumber_Valid_Test() {

        String phoneNumber ="07012345678";
        assertTrue(RegexProcessor.matchesPhoneNumber(phoneNumber));
    }

    @Test
    public void isEmail_Valid_Test() {
        String email = "philipmichaelonyekachi@gmail.com";
        assertTrue(RegexProcessor.matchesEmail(email));
    }

    @Test
    public void isTwoDiferentEmail_Valid_Test() {
        String emailOne = "philipmichaelonyekachi@yahoo.com";
        String emailTwo = "o.oladeji@semicolon.africa";
        assertTrue(RegexProcessor.matchesEmail(emailOne));
        assertTrue(RegexProcessor.matchesEmail(emailTwo));

    }

}