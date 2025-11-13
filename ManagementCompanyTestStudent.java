
/*
 * Class: CMSC203 
 * Instructor:Khandan Vahabzadeh Monshi
 * Description: Junit test for MGMT Company class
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

public class ManagementCompanyTestStudent {
	
	private ManagementCompany defaultCompany, basicCompany, fullCompany, copyCompany;
	private Property p1, p2, p3, p4, p5, p6, p7;
	
	@Before
	public void setUp() throws Exception
	{
		defaultCompany = new ManagementCompany();
		basicCompany = new ManagementCompany("Company", "12345", 10.0);
		fullCompany = new ManagementCompany("CompanyAgain","67890",15.0,0,0,10,10);
		
		//sample properties
		p1 = new Property("Build1","Rockville",1000.0,"John",1,1,2,2);
		p2 = new Property("Build2","Bethesda",2000.0,"Joe",3,3,2,2);
		p3 = new Property("Build3","Gaithersburg",1500.0,"Bill",6,1,2,2);
		p4 = new Property("Build4","Silver Spring",800.0,"Dick",1,5,2,2);
		p5 = new Property("Build5","Fredrick",1200.0,"Jill",7,7,2,2);
		p6 = new Property("Build6","ShadyGrove",1900.0,"Jome",5,5,2,2);
		p7 = new Property("Build7","Baltimore",700.0,"Susan",8,8,2,2); //GOES BEYOND MAX!!
		
		copyCompany = new ManagementCompany(fullCompany);
	}
	@After
	public void tearDown() throws Exception
	{
		defaultCompany = basicCompany = fullCompany = copyCompany = null;
		p1 = p2 = p3 = p4 = p5 = p6 = null;
		
	}
	
	//Constructors!
	@Test
	public void testDefaultCompany() 
	{
		assertEquals("",defaultCompany.getName());
		assertEquals("",defaultCompany.getTaxID());
		assertEquals(0.0,defaultCompany.getMgmFeePer());
		assertEquals("0,0,10,10",defaultCompany.getPlot().toString());
		assertEquals(0, defaultCompany.getPropertiesCount());
	}
	@Test
	public void testParameterizedConstructor()
	{
		assertEquals("Company",basicCompany.getName());
		assertEquals("12345", basicCompany.getTaxID());
		assertEquals(10.0, basicCompany.getMgmFeePer());
		assertEquals("0,0,10,10",basicCompany.getPlot().toString());
		assertEquals(0, basicCompany.getPropertiesCount());
	}
	@Test
	public void testFullConstructor()
	{
		assertEquals("CompanyAgain",fullCompany.getName());
		assertEquals("67890", fullCompany.getTaxID());
		assertEquals(15.0, fullCompany.getMgmFeePer());
		assertEquals("0,0,10,10",fullCompany.getPlot().toString());
		assertEquals(0, fullCompany.getPropertiesCount());
	}
	@Test
	public void testCopyConstructor()
	{
		assertEquals(fullCompany.getName(), copyCompany.getName());
		assertEquals(fullCompany.getTaxID(), copyCompany.getTaxID());
		assertEquals(fullCompany.getMgmFeePer(), copyCompany.getMgmFeePer());
		assertEquals(fullCompany.getPlot().toString(), copyCompany.getPlot().toString());
		assertEquals(fullCompany.getPropertiesCount(), copyCompany.getPropertiesCount());
	}
	//Test Getters/Setters
	@Test
	public void testGetterSetterName()
	{
		fullCompany.setName("CompanyTwo");
		assertEquals("CompanyTwo", fullCompany.getName());
	}
	@Test
	public void testGetterSetterTaxID()
	{
		fullCompany.setTaxID("55555");
		assertEquals("55555", fullCompany.getTaxID());
	}
	@Test
	public void testGetterSetterMgmFeePer()
	{
		fullCompany.setMgmFeePer(20.0);
		assertEquals(20.0, fullCompany.getMgmFeePer());
	}
	@Test
	public void testGetterSetterPlot()
	{
		Plot newPlot = new Plot (3,3,5,5);
		fullCompany.setPlot(newPlot);
		assertEquals("3,3,5,5", fullCompany.getPlot().toString());
	}
	
	//Add Property Test!
	@Test
	public void testAddPropertySuccess()
	{
		int index = basicCompany.addProperty(p1);
		assertEquals(0,index);
		assertEquals(1, basicCompany.getPropertiesCount());
	}
	@Test
	public void testAddPropertyNull()
	{
		assertEquals(-2, fullCompany.addProperty(null));
	}
	@Test
	public void testAddPropertyFull()
	{
		fullCompany.addProperty(p1);
		fullCompany.addProperty(p2);
		fullCompany.addProperty(p3);
		fullCompany.addProperty(p4);
		fullCompany.addProperty(p5);
		fullCompany.addProperty(p6);
		assertTrue(fullCompany.isPropertiesFull());
		assertEquals(-1, fullCompany.addProperty(p7));
	}
	@Test
	public void testAddPropertyOverlap()
	{
		fullCompany.addProperty(p1);
		Property overlap = new Property("Overlap", "City", 1200, "Owner", 1, 1, 2, 2);
		assertEquals(-4, fullCompany.addProperty(overlap));
	}
	
	@Test
	public void testAddPropertUsingParams()
	{
		int Index = fullCompany.addProperty("Property", "City", 2000.0, "Owner", 4, 4 , 2, 2);
		assertEquals(0, Index);
		
	}
	
	//Other Methods
	@Test
	public void testRemoveLastProperty()
	{
		fullCompany.addProperty(p1);
		fullCompany.addProperty(p2);
		assertEquals(2, fullCompany.getPropertiesCount());
		fullCompany.removeLastProperty();
		assertEquals(1, fullCompany.getPropertiesCount());
		
	}
	@Test
	public void testIsPropertiesFull()
	{
		fullCompany.addProperty(p1);
		fullCompany.addProperty(p2);
		fullCompany.addProperty(p3);
		fullCompany.addProperty(p4);
		fullCompany.addProperty(p5);
		fullCompany.addProperty(p6);
		
		assertTrue(fullCompany.isPropertiesFull());
	}	
	@Test
	public void testIsManagementFeeValid()
	{
		assertTrue(basicCompany.isManagementFeeValid());
		fullCompany.setMgmFeePer(150.0);
		assertFalse(fullCompany.isManagementFeeValid());
		fullCompany.setMgmFeePer(-1.0);
		assertFalse(fullCompany.isManagementFeeValid());
	}
	@Test
	public void testGetTotalRent()
	{
		fullCompany.addProperty(p1);
		fullCompany.addProperty(p2);
		assertEquals(3000.0, fullCompany.getTotalRent());
	}
	@Test
	public void testGetHighestRentProperty()
	{
		fullCompany.addProperty(p1);
		fullCompany.addProperty(p2);
		Property highest = fullCompany.getHighestRentProperty();
		assertEquals("Build2", highest.getPropertyName());
		assertEquals(2000.0, highest.getRentAmount());
	}
	
	@Test
	public void testGetHighestRentPropertyNoProperty()
	{
		assertNull(defaultCompany.getHighestRentProperty());
	}
	@Test
	public void testToString() {
		Property sampProperty = new Property ("Sunsational", "Beckman", 2613.0, "BillyBob Wilson",2,5,2,2);
		assertEquals(fullCompany.addProperty(sampProperty), 0);
		String expectedString = "List of the properties for CompanyAgain, taxID: 67890\n"
				+ "______________________________________________________\n"
				+ "Sunsational,Beckman,BillyBob Wilson,2613.0\n"
				+ "______________________________________________________\n"
				+"\n"
				+ " total management Fee: 391.95";
		System.out.println(expectedString);
		System.out.println(fullCompany.toString());
		assertEquals(expectedString, fullCompany.toString());
				
	}
}
