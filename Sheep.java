//Written by Aubrey Harris
public class Sheep implements Comparable<Sheep>
{
	private String name;
	private int shearTime;//How long it takes for the sheep to be sheared
	private int arriveTime;//Time the sheep arrives at
	public Sheep(String n, int sT, int aT)
	{
		name = n;
		shearTime = sT;
		arriveTime = aT;
	}
	public String getName()
	{
		return name;
	}
	public int getShearTime()
	{
		return shearTime;
	}
	public int getArriveTime()
	{
		return arriveTime;
	}
	public String toString()
	{
		return "Name: "+name+", Shear Time: "+shearTime+", Arrival Time: "+arriveTime;
	}
	public int compareTo(Sheep x)
	{
		if(x.getShearTime() != this.shearTime)//will return a negative number if this is less than that, positive if this is greater than that
			return this.shearTime-x.getShearTime();
		else//if shear times are equal, compare by name (alphabetically)
			return this.name.compareTo(x.getName());
	}
}
