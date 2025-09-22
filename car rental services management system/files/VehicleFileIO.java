package files;

import java.io.*;
import java.util.*;
import entity.*;
import manager.Inventory;

public class VehicleFileIO 
{

    public static void loadFromFile(Inventory inventory) 
	{
        try 
		{
            Scanner sc = new Scanner(new File("./files/vehicle.txt"));

            while (sc.hasNextLine()) 
			{
                String data[] = sc.nextLine().split(";");

                String type = data[0];
                String id = data[1];
                String model = data[2];

                if (type.equals("Car")) 
				{
                    int hours = Integer.parseInt(data[3]);
                    double cost = Double.parseDouble(data[4]);
                    String customername = data[5];
                    String customerphone = data[6];

                    inventory.addVehicleAtFirstEmpty(new Car(id, model, hours, cost, customername, customerphone));

                } 
				else if (type.equals("Bike")) 
				{
                    int hours = Integer.parseInt(data[3]);
                    double cost = Double.parseDouble(data[4]);
                    String customerphone = data[6];
                    String customername = data[5];
                    
					inventory.addVehicleAtFirstEmpty(new Bike(id, model, hours, cost, customername, customerphone));

                } 
				else if (type.equals("Bus")) 
				{
                    String driver = data[3];
                    int hours = Integer.parseInt(data[4]);
                    double cost = Double.parseDouble(data[5]);
                    String customerphone = data[6];
                    String customername = data[5];
                    
					inventory.addVehicleAtFirstEmpty(new Bus(id, model, driver, hours, cost, customername, customerphone));
                }
            }

            sc.close();

        } 
		catch (Exception e) 
		{
            System.out.println("Error loading from file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void writeInFile(Inventory inventory)
	{
        try 
		{
            FileWriter writer = new FileWriter(new File("./files/vehicle.txt"));
            Vehicle[] vehicles = inventory.getAll();

            for (int i = 0; i < vehicles.length; i++) 
			{
                Vehicle v = vehicles[i];
                if (v != null) 
				{
                    String line = "";

                    if (v instanceof Car) 
					{
                        Car c = (Car) v;
                        line = "Car;" + c.getVehicleId() + ";" + c.getModel() + ";" +
                               c.getHours() + ";" + c.getCost() + ";" +
                               c.getCustomerName() + ";" + c.getCustomerPhone() + "\n";

                    } 
					else if (v instanceof Bike) 
					{
                        Bike b = (Bike) v;
                        line = "Bike;" + b.getVehicleId() + ";" + b.getModel() + ";" +
                               b.getHours() + ";" + b.getCost() + ";" +
                               b.getCustomerName() + ";" + b.getCustomerPhone() + "\n";

                    } 
					else if (v instanceof Bus) 
					{
                        Bus bus = (Bus) v;
                        line = "Bus;" + bus.getVehicleId() + ";" + bus.getModel() + ";" +
                               bus.getDriver() + ";" + bus.getHours() + ";" + bus.getCost() + ";" +
                               bus.getCustomerName() + ";" + bus.getCustomerPhone() + "\n";
                    }

                    writer.write(line);
                }
            }

            writer.close();

        }
		catch (IOException e)
		{
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}