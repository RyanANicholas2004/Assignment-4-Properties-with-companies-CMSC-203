
/*
 * Class: CMSC203 
 * Instructor:Khandan Vahabzadeh Monshi
 * Description: Junit test for property
 * Due: 11/12/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Ryan Nicholas
*/
import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class PropertyTestStudent
{
	private Property defaultProperty, paramProperty, fullProperty, copyProperty;
	private Plot testPlot;
	
	@Before
	public void setUp() throws Exception
	{
		defaultProperty = new Property();
		paramProperty = new Property("HomeStone", "Nowhere", 2500.0, "Gary");
		fullProperty = new Property("Noneya", "Rockville", 3000.0, "Dale", 1, 2, 3 , 4);
		copyProperty = new Property(fullProperty);
		testPlot = new Plot(5, 5 , 6 , 6);
	}
	@After
	public void tearDown() throws Exception
	{
		defaultProperty = paramProperty = fullProperty = copyProperty = null;
		testPlot = null;
	}
	
	/**
	 * Constructors
	 */
	
	@Test
	public void testDefaultConstructor()
	{
		assertEquals("", defaultProperty.getPropertyName());
		assertEquals("", defaultProperty.getCity());
		assertEquals("", defaultProperty.getOwner());
		assertEquals(0.0,defaultProperty.getRentAmount());
		assertEquals("0,0,1,1", defaultProperty.getPlot().toString());
	}
	
	@Test
	public void testFourArgConstructor()
	{
		assertEquals("HomeStone", paramProperty.getPropertyName());
		assertEquals("Nowhere", paramProperty.getCity());
		assertEquals("Gary", paramProperty.getOwner());
		assertEquals(2500.0,paramProperty.getRentAmount());
		assertEquals("0,0,1,1", paramProperty.getPlot().toString());
	}
	
	@Test
	public void testEightArgConstructor()
	{
		assertEquals("Noneya", fullProperty.getPropertyName());
		assertEquals("Rockville", fullProperty.getCity());
		assertEquals("Dale", fullProperty.getOwner());
		assertEquals(3000.0, fullProperty.getRentAmount());
		assertEquals("1,2,3,4", fullProperty.getPlot().toString());
	}
	
	@Test
	public void testCopyConstructor()
	{
		assertEquals(fullProperty.getPropertyName(), copyProperty.getPropertyName());
		assertEquals(fullProperty.getCity(), copyProperty.getCity());
		assertEquals(fullProperty.getOwner(), copyProperty.getOwner());
		assertEquals(fullProperty.getRentAmount(), copyProperty.getRentAmount());
		assertEquals(fullProperty.getPlot().toString(), copyProperty.getPlot().toString());
	}
	
	//Getters/Setters
	@Test
	public void testPropertyNameGetterSetter()
	{
		paramProperty.setPropertyName("GoodDale");
		assertEquals("GoodDale", paramProperty.getPropertyName());
	}
	
	@Test
	public void testCityGetterSetter() 
	{
		paramProperty.setCity("Gaithersburg");
		assertEquals("Gaithersburg", paramProperty.getCity());
	}
	@Test
	public void testOwnerGetterSetter()
	{
		paramProperty.setOwner("Bob");
		assertEquals("Bob",paramProperty.getOwner());
	}
	@Test
	public void testRentAmountGetterSetter()
	{
		paramProperty.setRentAmount(1200.9);
		assertEquals(1200.9,paramProperty.getRentAmount());
	}
	@Test
	public void testPlotGetterSetter()
	{
		paramProperty.setPlot(testPlot);
		assertEquals("5,5,6,6", paramProperty.getPlot().toString());
	}
	
	//To string
	public void testToString()
	{
		assertEquals("HomeStone,Nowhere,Gary,2500.0", paramProperty.toString());
	}
}