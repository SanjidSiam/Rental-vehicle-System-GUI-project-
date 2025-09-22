package entity;

public class Bike extends Vehicle
{
    private int maximumPerson = 2;
    private int hours;
    private double rate = 500;

    public Bike()
    {
        super();
    }

    public Bike(String vehicleId, String model, int hours, double cost, String customerName, String customerPhone)
    {
        super(vehicleId, model, hours, cost, customerName, customerPhone);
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

    public double calculateRent()
    {
        return hours * rate;
    }

    public void displayDetails()
    {
        System.out.println("Type           : Bike");
        System.out.println("ID             : " + getVehicleId());
        System.out.println("Model          : " + getModel());
        System.out.println("Hours Rented   : " + getHours());
        System.out.println("Rent Cost      : " + getCost());
        System.out.println("Customer Name  : " + getCustomerName());
        System.out.println("Customer Phone : " + getCustomerPhone());
        System.out.println("-------------------------------");
    }

    public String toString()
    {
        return "Type           : Bike\n" +
               "ID             : " + getVehicleId() + "\n" +
               "Model          : " + getModel() + "\n" +
               "Hours Rented   : " + getHours() + "\n" +
               "Rent Cost      : " + getCost() + "\n" +
               "Customer Name  : " + getCustomerName() + "\n" +
               "Customer Phone : " + getCustomerPhone() + "\n" +
               "-------------------------------";
    }
}