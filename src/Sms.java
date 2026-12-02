public class Sms implements NotificationCentre{
    @Override
    public String sendMessages(String message) {
       return("sending messages via SMS: " + message);

    }

}
