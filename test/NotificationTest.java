import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class NotificationTest {
    @Test
    public void testThatMessageCanBeSentThroughSMSNotification() {

        NotificationCentre Sms = new Sms();
        String message = Sms.sendMessages("Hello, how have u been?");

        assertEquals("sending messages via SMS: Hello, how have u been?", message);
    }

    @Test
    public void testThatMessageCanBeSentViaPushNotification(){
        NotificationCentre PushNotification = new PushNotification();
        String message = PushNotification.sendMessages("Hello, how have u been?");

        assertEquals("sending messages via Push notification: Hello, how have u been?", message);
    }

    @Test
    public void testThatMessageCanBeSentViaEmail(){
        NotificationCentre Email = new Email();
        String message = Email.sendMessages("Hello, how have u been?");

        assertEquals("sending messages via Email: Hello, how have u been?", message);
    }


}
