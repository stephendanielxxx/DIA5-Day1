public class Honda extends Car implements NotificationInterface, CustomInterface{

    @Override
    public void sendNotification() {

    }

    @Override
    public void formatMessage() {

    }

    @Override
    public boolean validateMessage(String message) {
        return false;
    }

    @Override
    public Car selectCar() {
        return null;
    }

    @Override
    public void custom() {

    }

    //polymorphism example
    public void setSpeed(int speed){}
    public void setSpeed(int speed, int limit){}

    @Override
    void setLicense() {

    }
}
