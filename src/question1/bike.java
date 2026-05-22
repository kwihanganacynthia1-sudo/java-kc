package question1;

public class bike extends vehicle{
    String brand;
    double rentalprice;

    public bike(String brand, double rentalprice) {
        super(brand, rentalprice);
        this.brand=brand;
        this.rentalprice=rentalprice;
    }
    private double calculateRentalprice(int days){
        return (rentalprice*days)-10; //discount of 10
    }

    @Override
    public String toString() {
        return "bike{" +
                "brand='" + brand + '\'' +
                ", rentalprice=" + rentalprice +
                '}';
    }
}


