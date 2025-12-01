//Written by Aubrey Harris
import java.util.Scanner;
import java.io.File;
public class SheepScheduler
{
	private MinHeap<Sheep> herdWait;
	private Sheep[] herdArrive;
	private static final String DELIM = "\t";
	private static final int FINAL_LENGTH = 3;
	private static final int HERD_SIZE = 50;
	public SheepScheduler()
	{
		herdWait = new MinHeap<Sheep>();
		herdArrive = new Sheep[HERD_SIZE];
	}
	public void readFile(String fileName)
	{
		try {
			int i = 0;
			Scanner fileReader = new Scanner(new File("./"+fileName));
			while(fileReader.hasNextLine()) {
				String[] splitLine = fileReader.nextLine().split(DELIM);
				if(splitLine.length != FINAL_LENGTH)
					continue;
				Sheep ex = new Sheep(splitLine[0],Integer.parseInt(splitLine[1]),Integer.parseInt(splitLine[2]));
				if(herdArrive[herdArrive.length-1]!=null)//double size of herdArrive if it is full
					resizeHerdArrive();
				herdArrive[i]= ex;
				i++;
			}
			fileReader.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	public void makeSchedule()
	{
		herdArriveTrim();//trim off null values so do not have to check if elements are != null
		sortHerdArrive(herdArrive);
		int i = 0;
		int time = 0;
		
		while(i < herdArrive.length || !herdWait.amIEmpty())
		{
			if(herdWait.amIEmpty()) {
				time = herdArrive[i].getArriveTime();
				herdWait.add(herdArrive[i]);
				i++;
			}
			//remove and print first sheep in heap (so can't be moved down by shear time when next are added)
			Sheep ex = herdWait.remove();
			time += ex.getShearTime();
			System.out.println(ex);
			//Add all sheep who arrive while removed sheep is being sheared
			while(i < herdArrive.length && herdArrive[i].getArriveTime() <= time) {
				herdWait.add(herdArrive[i]);
				i++;
			}
		}
	}
	//Method: sorts herd arrive by first to last arrival time
	public void sortHerdArrive(Sheep[] a)
	{
		int size = a.length;
		if(size < 2)
			return;
		int mid = size/2; //middle index
		int leftSize = mid;
		int rightSize = size - mid;
		Sheep[] left = new Sheep[leftSize];
		Sheep[] right = new Sheep[rightSize];
		for(int i = 0; i < mid; i++) {
			left[i] = a[i];
		}
		for(int i = mid; i < size; i++) {
			right[i-mid] = a[i];
		}
		sortHerdArrive(left);
		sortHerdArrive(right);
		int i = 0; //LEFT
		int j = 0; //RIGHT
		int k = 0; //A- The merge array
		while(i<leftSize && j<rightSize)
		{
			if(left[i].getArriveTime()<right[j].getArriveTime()) {
				a[k] = left[i];
				i++;
				k++;
			}
			else {
				a[k] = right[j];
				j++;
				k++;
			}
		}
		while(i<leftSize)
		{
			a[k] = left[i];
			i++;
			k++;
		}
		while(j<rightSize)
		{
			a[k] = right[j];
			j++;
			k++;
		}
	}
	//Method: doubles the size of herdArrive array
	public void resizeHerdArrive()
	{
		Sheep[] temp = new Sheep[herdArrive.length*2];
		for(int i = 0; i < herdArrive.length; i++)
		{
			temp[i] = herdArrive[i];
		}
		herdArrive = temp;
	}
	public void herdArriveTrim()
	{
		int x = 0;
		for(int i = 0; i < herdArrive.length; i++) {
			if(herdArrive[i] != null)
				x++;
		}
		Sheep[] temp = new Sheep[x];
		for(int i = 0; i < temp.length; i++) {
			temp[i] = herdArrive[i];
		}
		herdArrive = temp;
	}
}
