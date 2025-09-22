package entity;

public class Vehicle 
{
    private String vehicleId;
    private String model;
    private int hours;
    private double cost;
    private String customerName;
    private String customerPhone;

    public Vehicle() 
	{
		
	}

    public Vehicle(String vehicleId, String model, int hours, double cost, String customerName, String customerPhone) 
	{
        this.vehicleId = vehicleId;
        this.model = model;
        this.hours = hours;
        this.cost = cost;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
    }

    public void setVehicleId(String vehicleId) 
	{
		this.vehicleId = vehicleId;
	}
    public String getVehicleId() 
	{
		return vehicleId;
	}

    public void setModel(String model)
	{
		this.model = model;
	}
    public String getModel() 
	{
		return model;
	}

    public void setHours(int hours)
	{
		 this.hours = hours;
	}
    public int getHours() 
	{
		return hours;
	}

    public void setCost(double cost) 
	{
		 this.cost = cost;
	}
    public double getCost() 
	{
		 return cost;
	}
    public void setCustomerName(String customerName)
	{
		this.customerName = customerName;
	}
    public String getCustomerName() 
	{
		 return customerName; 
	}

    public void setCustomerPhone(String customerPhone) 
	{
		this.customerPhone = customerPhone; 
	}
    public String getCustomerPhone()
	{
		 return customerPhone; 
	}

    public void displayDetails()
	{
        System.out.println("Vehicle Id      : " + vehicleId);
        System.out.println("Vehicle Model   : " + model);
        System.out.println("Hours Rented    : " + hours);
        System.out.println("Rent Cost       : " + cost);
        System.out.println("Customer Name   : " + customerName);
        System.out.println("Customer Phone  : " + customerPhone);
    }

    public void addOrUpdate(String vehicleId, String model, int hours, double cost, String customerName, String customerPhone) 
	{
        this.vehicleId = vehicleId;
        this.model = model;
        this.hours = hours;
        this.cost = cost;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
    }
}