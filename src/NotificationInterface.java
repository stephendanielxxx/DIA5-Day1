public interface NotificationInterface {
    void sendNotification();
    void formatMessage();
    boolean validateMessage(String message);
    Car selectCar();
}
