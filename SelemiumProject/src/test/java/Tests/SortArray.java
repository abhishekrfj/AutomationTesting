package Tests;

public class SortArray {

	public static void main(String[] args) {
		int temp;
		int arr[] = { 54, 44, 53, 43, 10, 85, 41, 23, 60 };
		for (int i = 0; i < arr.length ; i++) {
			for (int j = i+1; j < arr.length; j++) {
				if (arr[i] < arr[j]) {
					//temp   =   arr[i];
					//arr[i] = arr[j];
					//arr[j] = temp;
	//swapping without variable	
					arr[i]=arr[i]+arr[j];
					arr[j]=arr[i]-arr[j];
					arr[i]=arr[i]-arr[j];

				}
			}
		}
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}

}
