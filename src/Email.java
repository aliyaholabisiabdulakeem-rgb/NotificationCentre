public class Email implements NotificationCentre {
@Override
    public String sendMessages(String message) {
    return("sending messages via Email: " + message);
    }
}