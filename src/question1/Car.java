package question1;

public class Car extends vehicle{
    String brand;
    double rentalprice;

    public Car(String brand, double rentalprice) {
        super(brand, rentalprice);
        this.brand=brand;
        this.rentalprice=rentalprice;
    }
    private double calculateRentalprice(int days){
        return rentalprice*days;
    }


    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", rentalprice=" + rentalprice +
                '}';
    }


}
