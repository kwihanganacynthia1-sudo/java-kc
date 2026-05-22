package question1;

public class vehicle {
    String brand;
    double rentalprice;
    public vehicle(String brand,double rentalprice){
        this.brand=brand;
        this.rentalprice=rentalprice;
    }

    public double getRentalprice() {
        return rentalprice;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setRentalprice(double rentalprice) {
        this.rentalprice = rentalprice;
    }
    private double calculateRentalprice(int days){
        return 0;
    }
    public void showdetails(){
        System.out.println("BRAND:"+brand);
        System.out.println("RENTALPRICE"+rentalprice);

    }
    @Override
    public String toString() {
        return "vehicle{" +
                "brand='" + brand + '\'' +
                ", rentalprice=" + rentalprice +
                '}';
    }






}
