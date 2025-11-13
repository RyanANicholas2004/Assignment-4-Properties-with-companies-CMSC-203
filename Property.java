/*
 * Class: CMSC203 
 * Instructor:Khandan Vahabzadeh Monshi
 * Description: Property class
 * Due: 11/12/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Ryan Nicholas
*/



public class Property {
	private String city;
	private String owner;
	private Plot plot;
	private String propertyName;
	private double rentAmount;
	
	/**
	 * no arg constructor
	 */
	Property()
	{
		this.propertyName = "";
		this.city = "";
		this.owner = "";
		this.rentAmount = 0.0;
		this.plot = new Plot();
	}
	/**
	 * Constructor with 4 params
	 * @param propertyName, name of property
	 * @param city,  city name
	 * @param rentAmount, rent ammount to be paid
	 * @param owner, owner of property
	 */
	Property(String propertyName, String city, double rentAmount, String owner)
	{
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		this.plot = new Plot();
	}
	/**
	 * constructor with 8 params
	 * @param propertyName, name of property
	 * @param city,  city name
	 * @param rentAmount, rent ammount to be paid
	 * @param owner, owner of property
	 * @param x, x value for plot
	 * @param y, y value for plot
	 * @param width, width for plot
	 * @param depth, depth for plot
	 */
	Property(String propertyName, String city, double rentAmount, String owner, int x, int y, int width, int depth)
	{
		this.propertyName = propertyName;
		this.city = city;
		this.rentAmount = rentAmount;
		this.owner = owner;
		this.plot = new Plot(x,y,width,depth);
	}
	/**
	 *  copy constructor
	 * @param otherProperty, the plot to copy
	 */
	Property(Property otherProperty)
	{
		this.propertyName = otherProperty.propertyName;
		this.city = otherProperty.city;
		this.rentAmount = otherProperty.rentAmount;
		this.owner = otherProperty.owner;
		this.plot = new Plot(otherProperty.plot);
	}
	
	/**
	 * Getters
	 */
	public String getPropertyName()
	{
		return propertyName;
	}
	public String getCity()
	{
		return city;
	}
	public double getRentAmount()
	{
		return rentAmount;
	}
	public String getOwner()
	{
		return owner;
	}
	public Plot getPlot()
	{
		return plot;
	}
	
	/**
	 * Setters
	 */
    public void setPropertyName(String propertyName) 
    {
    	this.propertyName = propertyName;
    }
    public void setCity(String city)
    {
    	this.city = city;
    }
    public void setRentAmount(double rentAmount) 
    {
    	this.rentAmount = rentAmount;
    }
    public void setOwner(String owner) 
    {
    	this.owner = owner;
    }
    public void setPlot(Plot plot) 
    { 
        this.plot = new Plot(plot); 
    }
    /**
     * turns property into a string and returns that string
     */
    @Override
    public String toString()
    {
    	return propertyName + "," + city + "," + owner + "," + rentAmount;
    }

}
