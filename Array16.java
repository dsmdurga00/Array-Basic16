package arrays;

import java.util.Arrays;

public class Array16 {

	public static void main(String[] args) {
		
		System.out.println("Insertaion Operation Arrays.........\n");
		
		int [] arr = {2,30,5,50,60};
		int index = 2;
		int value = 100;
		
		int[] newArr = new int[arr.length+1];
		
		for(int i=0; i<index;i++)
		{
			newArr[i] = arr[i];
		}
		
		newArr[index]  = value;
		
		for(int i=index; i<arr.length;i++)
		{
			newArr[i+1] = arr[i];
			
		}
		for(int x: newArr)
		{
			System.out.print(x + " ");
		}
		
		
	}

}
