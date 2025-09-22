package entity;

public class Bus extends Vehicle
{
    private int maximumPerson = 40;
    private int hours;
    private double rate = 3000;
    private String driver;

    public Bus()
    {
        super();
    }

    public Bus(String vehicleId, String model, String driver,int hours, double cost,String customerName, String customerPhone)
    {
        super(vehicleId, model, hours, cost, customerName, customerPhone);
        this.driver = driver;
        this.hours = hours;
    }

    public int getHours()
    {
        return hours;
    }
    public void setHours(int hours)
    {
        this.hours = hours;
    }

    public String getDriver()
    {
        return driver;
    }
    public void setDriver(String driver)
    {
        this.driver = driver;
    }

    public double calculateRent()
    {
        return hours * rate;
    }

    @Override
    public void displayDetails()
    {
        System.out.println("Type           : Bus");
        System.out.println("ID             : " + getVehicleId());
        System.out.println("Model          : " + getModel());
        System.out.println("Driver         : " + getDriver());
        System.out.println("Hours Rented   : " + getHours());
        System.out.println("Rent Cost      : " + getCost());
        System.out.println("Customer Name  : " + getCustomerName());
        System.out.println("Customer Phone : " + getCustomerPhone());
        System.out.println("-------------------------------");
    }

    @Override
    public String toString()
    {
        return "Type           : Bus\n" +
               "ID             : " + getVehicleId() + "\n" +
               "Model          : " + getModel() + "\n" +
               "Driver         : " + getDriver() + "\n" +
               "Hours Rented   : " + getHours() + "\n" +
               "Rent Cost      : " + getCost() + "\n" +
               "Customer Name  : " + getCustomerName() + "\n" +
               "Customer Phone : " + getCustomerPhone() + "\n" +
               "-------------------------------";
    }
}