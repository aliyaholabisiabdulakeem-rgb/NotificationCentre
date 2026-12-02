public class PushNotification implements NotificationCentre {
    @Override
    public String sendMessages(String message){
    return("sending messages via Push notification: " + message);
    }

}
