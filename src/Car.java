public abstract class Car {
    //alt + insert untuk generate setter getter
    private int price;
    private String plate;

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getPlate() {
        return plate;
    }

    public void setPlate(String plate) {
        this.plate = plate;
    }

    abstract void setLicense();
}
