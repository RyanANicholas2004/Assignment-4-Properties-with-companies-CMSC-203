
/*
 * Class: CMSC203 
 * Instructor:Khandan Vahabzadeh Monshi
 * Description: Junit Test for Plot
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

public class PlotTestStudent {
	private Plot defaultPlot, paramPlot, copyPlot;
	
	@Before
	public void setUp() throws Exception
	{
		defaultPlot = new Plot();
		paramPlot = new Plot(2,3,4,5);
		copyPlot = new Plot(paramPlot);
	}
	
	@After
	public void tearDown() throws Exception
	{
		copyPlot = defaultPlot = paramPlot = null;
	}
	
	
	//Constructors
	 @Test
	 public void testDefaultConstructor() 
	 {
		 assertEquals(0, defaultPlot.getX());
		 assertEquals(0, defaultPlot.getY());
		 assertEquals(1, defaultPlot.getWidth());
		 assertEquals(1, defaultPlot.getDepth());
	 }
	 @Test
	 public void testParameterizedConstructor() 
	 {
		 assertEquals(2, paramPlot.getX());
		 assertEquals(3, paramPlot.getY());
		 assertEquals(4, paramPlot.getWidth());
		 assertEquals(5, paramPlot.getDepth());
	 }
	 @Test
	 public void testCopyConstructor()
	 {
		 assertEquals(paramPlot.getX(), copyPlot.getX());
		 assertEquals(paramPlot.getY(), copyPlot.getY());
		 assertEquals(paramPlot.getWidth(), copyPlot.getWidth());
		 assertEquals(paramPlot.getDepth(), copyPlot.getDepth());
	 }
	 
	 
	 //testing getters/setter
	 @Test
	 public void testSettersAndGetters()
	 {
		 defaultPlot.setX(5);
		 defaultPlot.setY(10);
		 defaultPlot.setWidth(25);
		 defaultPlot.setDepth(30);
		 
		 assertEquals(5, defaultPlot.getX());
		 assertEquals(10, defaultPlot.getY());
		 assertEquals(25, defaultPlot.getWidth());
		 assertEquals(30, defaultPlot.getDepth());
	 }
    
    //testing to string method
    @Test
    public void testToString()
    {
    	assertEquals("0,0,1,1", defaultPlot.toString());
    	assertEquals("2,3,4,5", paramPlot.toString());
    }
    
    /**
     * Testing Overlaps
     */
    @Test
    public void testOverlapsTrue() //tests if plots that overlap return true
    {
    	Plot p1 = new Plot (0,0,4,4);
    	Plot p2 = new Plot (2,2,4,4);
    	assertTrue(p1.overlaps(p2));
    	assertTrue(p2.overlaps(p1));
    }
    
    @Test 
    //Tests if plots that dont overlap return false
    public void testOverlapsFalse()
    {
    	Plot p1 = new Plot (0,0,2,2);
    	Plot p2 = new Plot (3,3,2,2);
    	assertFalse(p1.overlaps(p2));
    	assertFalse(p2.overlaps(p1));
    }
    
    @Test
    //tests if overlap is still false even if edge is touching
    public void testOverlapsFalseTouching()
    {
    	Plot p1 = new Plot (0,0,2,2);
    	Plot p2 = new Plot (2,0,2,2);
    	assertFalse(p1.overlaps(p2));
    }
    
    //Testing Encompasses
    @Test
    //Tests if returns true if encompasses
    public void testEncompassesTrue()
    {
    	Plot outer = new Plot(0,0,10,10);
    	Plot inner = new Plot(2,2,3,3);
    	assertTrue(outer.encompasses(inner));
    }
    
    @Test
    //tests if still false when outside of the side bound (partially contained)
    public void testEncompassesPartiallyContainedFalse()
    {
    	Plot outer = new Plot(1,1,10,10);
    	Plot inner = new Plot(0,2,3,3);
    	assertFalse(outer.encompasses(inner));
    }
    
    @Test
    //tests if still false when outside the bottom (not contained)
    public void testEncompassesNotContainedFalse()
    {
    	Plot outer = new Plot(0,0,10,10);
    	Plot inner = new Plot(2,8,3,3);
    	assertFalse(outer.encompasses(inner));
    }
    
    
    


}
