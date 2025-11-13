/*
 * Class: CMSC203 
 * Instructor:Khandan Vahabzadeh Monshi
 * Description: MGMT Company class
 * Due: 11/12/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Ryan Nicholas
*/

public class ManagementCompany 
{
	/**
	 * ---Constants---
	 */
	public static final int MAX_PROPERTY = 5;
	public static final int MGMT_WIDTH = 10;
	public static final int MGMT_DEPTH = 10;
	
	/**
	 * ---Vars---
	 */
	private String name;
	private String taxID;
	private double mgmFeePer;
	private Plot plot;
	private Property[] properties;
	private int numberOfProperties;
	
	/**
	 * ---Constructors---
	 */
	
	
	/**
	 * Default constructor, constructs new company
	 */
	public ManagementCompany()
	{
		this.name = "";
		this.taxID = "";
		this.mgmFeePer = 0.0;
		this.plot = new Plot(0,0,MGMT_WIDTH,MGMT_DEPTH);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}
	
	/**
	 * Constructor with name, taxID and management fee percentage, constructs new company
	 */
	public ManagementCompany(String name, String taxID, double mgmFeePer)
	{
		this.name = name;
		this.taxID = taxID;
		this.mgmFeePer = mgmFeePer;
		this.plot = new Plot(0,0,MGMT_WIDTH,MGMT_DEPTH);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}
	/**
	 * Constructor with everything, constructs new company
	 */
	public ManagementCompany(String name, String taxID, double mgmFeePer, int x, int y, int width, int depth)
	{
		this.name = name;
		this.taxID = taxID; 
		this.mgmFeePer = mgmFeePer;
		this.plot = new Plot(x,y,width,depth);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = 0;
	}
	/**
	 * Copy constructor, takes other company and copies it into new company
	 */
	public ManagementCompany(ManagementCompany otherCompany)
	{
		this.name = otherCompany.name;
		this.taxID = otherCompany.taxID; 
		this.mgmFeePer = otherCompany.mgmFeePer;
		this.plot = new Plot (otherCompany.plot);
		this.properties = new Property[MAX_PROPERTY];
		this.numberOfProperties = otherCompany.numberOfProperties;
		for (int i = 0; i < otherCompany.numberOfProperties; i++)
		{
			this.properties[i] = new Property(otherCompany.properties[i]);
		}
	}
	/**
	 *--- Getters---
	 */
	public String getName()
	{
		return name;
	}
	public String getTaxID()
	{
		return taxID;
	}
	public double getMgmFeePer()
	{
		return mgmFeePer;
	}
	public Plot getPlot()
	{
		return plot;
	}
	public Property[] getProperties()
	{
		return properties;
	}
	public int getPropertiesCount()
	{
		return numberOfProperties;
	}
	/**
	 * ---Setters---
	 */
	public void setName(String name)
	{
		this.name = name;
	}
	public void setTaxID(String taxID)
	{
		this.taxID= taxID;
	}
	public void setMgmFeePer(double mgmFeePer)
	{
		this.mgmFeePer = mgmFeePer;
	}
	public void setPlot(Plot plot)
	{
		this.plot = new Plot(plot);
	}
	
	/**
	 * ---Add Property Methods---
	 */
	
	/**
	 * Adds a property to the management company or returns a error if conditions are not met
	 * @param property, is the property to be added to Management company
	 * @return index of property if successful
	 * -1 if array is full
	 * -2 is property is null
	 * -3 if its not ecompassed by the company plot
	 * -4 if the property overlaps a existing property
	 */
	public int addProperty(Property property)
	{
		if (property == null)
		{
			return -2;
		}
		if (numberOfProperties >= MAX_PROPERTY) //check if array is full
		{
			return -1;
		}
		if (!this.plot.encompasses(property.getPlot())) //Check if company does not encompass property plot
		{
			return -3;
		}
		//loop to check for overlap
		for(int i = 0; i < numberOfProperties; i++)
		{
			if(property.getPlot().overlaps(properties[i].getPlot()))
			{
				return -4;
			}
		}
		//if all tests pass, add new property to properties then return index
		properties[numberOfProperties] = new Property(property);
		numberOfProperties++;
		return numberOfProperties - 1;
	}
	/**
	 * adds property to array with the following params
	 * 
	 * @param name, name of property
	 * @param city, city property is in
	 * @param rent, rent to be paid
	 * @param owner, owner of property
	 * @return index of property if successful
	 * -1 if array is full
	 * -2 is property is null
	 * -3 if its not ecompassed by the company plot
	 * -4 if the property overlaps a existing property
	 */
	public int addProperty(String name, String city, double rent, String owner)
	{
		Property property = new Property(name, city, rent, owner);
		return addProperty(property);
	}
	/**
	 *adds property with the following params 
	 * 
	 * @param name, property name
	 * @param city, city name
	 * @param rent, rent of property
	 * @param owner, owner of property
	 * @param x, x value of plot
	 * @param y, y value of plot
	 * @param width, width of plot
	 * @param depth, depth of plot
	 * @return index of property if successful
	 * -1 if array is full
	 * -2 is property is null
	 * -3 if its not ecompassed by the company plot
	 * -4 if the property overlaps a existing property
	 */
	public int addProperty(String name, String city, double rent, String owner, int x, int y,int width,int depth)
	{
		Property property = new Property(name, city, rent, owner, x, y, width, depth);
		return addProperty(property);
	}
	
	/**
	 *--- Other methods---
	 */
	
	/**
	 * This method removes the last property in the properties arrays list, turning it into a null
	 */
	public void removeLastProperty()
	{
		if (numberOfProperties > 0)
		{
			properties[numberOfProperties - 1] = null;
			numberOfProperties--;
		}
	}
	/**
	 * Method checks if properties are full
	 * @return
	 * true if its full
	 * false if it isnt
	 */
	public boolean isPropertiesFull()
	{
		return numberOfProperties >= MAX_PROPERTY;
	}
	/**
	 * Method checks if percentage is between 0 to 100 percent
	 * @return, true if in range
	 * false if it isnt
	 */
	public boolean isManagementFeeValid()
	{
		return mgmFeePer >=0 && mgmFeePer <=100;
	}
	/**
	 * This method goes through each of the properties and gets the total rent
	 * @return, returns the total rent as a double
	 */
	public double getTotalRent()
	{
		double total = 0;
		for (int i = 0; i < numberOfProperties; i++)
		{
			total += properties[i].getRentAmount();
		}
		return total;
	}
	/**
	 * Method searches for the index of the property with the highest rent
	 * 
	 * @return -1 if no properties else return the index of the highest rent property
	 */
	private int getHighestRentPropertyIndex()
	{
		if (numberOfProperties == 0) //error code if no properties exist
		{
			return -1;
		}
		int index = 0;
		for (int i = 0; i < numberOfProperties; i++)
		{
			if (properties[i].getRentAmount() > properties[index].getRentAmount())
			{
				index = i;
			}
		}
		return index;
	}
	/**
	 * uses get highest rent property index to get highest rent property
	 * 
	 * @return null if no properties, if properties return the one with highest rent
	 */
	public Property getHighestRentProperty()
	{
		int index = getHighestRentPropertyIndex();
		
		if(index == - 1)
		{
			return null;
		}
		return properties[index];
	}
	
	/**
	 * To String Method
	 */
	@Override
	public String toString()
	{
		String s = "List of the properties for " + name + ", taxID: " + taxID + 
				"\n______________________________________________________\n";
		//Go through properties and print them to string if they are not null
		for(int i = 0; i < numberOfProperties; i++)
		{
			if(properties[i] != null)
			{
				s+= properties[i].toString() + "\n"; 
			}
			
		}
		s+= "______________________________________________________\n";
		double totalFee = getTotalRent() * (mgmFeePer / 100.0);
		s+= "\n total management Fee: " + totalFee;
		return s;
		
	}
	
}
