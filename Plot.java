/*
 * Class: CMSC203 
 * Instructor:Khandan Vahabzadeh Monshi
 * Description: Plot class
 * Due: 11/12/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
assignment independently. 
 * I have not copied the code from a student or any source. 
 * I have not given my code to any student.
 * Print your Name here: Ryan Nicholas
*/


public class Plot {
	private int depth;
	private int width;
	private int x;
	private int y;
	/**
	 * No arg constructor
	 */
	Plot()
	{
		this.x=0;
		this.y=0;
		this.width=1;
		this.depth=1;
	}
	/**
	 * Parameterized Constructor
	 * @param x, is the x coordinate of the plot
	 * @param y, is the y coordinate of the plot
	 * @param depth, depth of the plot
	 * @param width, width of the plot
	 */
	Plot(int x, int y, int width, int depth)
	{
		this.x = x;
		this.y = y;
		this.depth = depth;
		this.width = width;
	}
	/**
	 * Copy constructor
	 * @param otherPlot, the plot to copy
	 */
	public Plot(Plot otherPlot)
	{
		this.x = otherPlot.x;
		this.y = otherPlot.y;
		this.width = otherPlot.width;
		this.depth = otherPlot.depth;
	}
	
	/**
	 * getters
	 */
	public int getX()
	{
		return x;
	}
	public int getY()
	{
		return y;
	}
	public int getDepth()
	{
		return depth;
	}
	public int getWidth()
	{
		return width;
	}
	/**
	 * Setters
	 */
	public void setX(int x)
	{
		this.x = x;
	}
	public void setY(int y)
	{
		this.y =y;
	}
	public void setDepth(int depth)
	{
		this.depth = depth;
	}
	public void setWidth(int width)
	{
		this.width = width;
	}
	/**
	 * 
	 * @param plot, the plot that we are going to test
	 * @return true if the plots overlap, false if not
	 */
	public boolean overlaps(Plot plot)
	{
		// no overlap if plot is not to the left or right or ontop of or below another one
		if(plot.x + plot.width <= this.x || plot.x >= this.x + this.width || 
				plot.y + plot.depth <= this.y || plot.y >= this.y + this.depth)
		{
			return false;
		}
		return true;
	}
	/**
	 * 
	 * @param plot, is the plot to test and see if its fully encomposing or not
	 * @return true if this plot fully contains other, false if not.
	 */
	public boolean encompasses(Plot plot)
	{
		boolean withinLeft = plot.x >= this.x; // if plots left edge is inside or outside other plots left edge
		boolean withinRight = plot.x + plot.width <= this.x + this.width; //if plots right edge is inside or outside other plots right edge
		boolean withinTop = plot.y >= this.y; //if plots top edge is inside or outsied other plots left edge
		boolean withinBottom =  plot.y + plot.depth <= this.y + this.depth; //if plots bottom edge is inside or outside other plots bottom edge
		
		return withinLeft && withinRight && withinTop && withinBottom;
	}
	/**
	 * turns plot into a string and returns the string
	 */
	@Override
	public String toString()
	{
		return x + "," + y + "," + width + "," + depth;
	}
	
	
	

}
