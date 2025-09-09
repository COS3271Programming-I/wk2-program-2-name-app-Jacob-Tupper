package name_APP;
//Jacob Tupper
//Week 2-Program 1-Encouragement App

//Importing scanner
import java.util.Scanner;

public class Name_APP {
	//Renaming System in as userinput
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
		//Creating variables
		String Full_Name;
		int Age;
		double Sleep_Hrs;
		
		//Collecting information from user
		System.out.println("Enter your Name(First and Last): ");
		Full_Name = userinput.nextLine();
		
		System.out.println("Enter Age: ");
		Age = userinput.nextInt();
		
		System.out.println("Enter the Average amount of sleep per day as a decimal(0.25 = 15 Min): ");
		Sleep_Hrs = userinput.nextDouble();
		
		//Sending the information from user to the console 
		System.out.println("Full Name: "+ Full_Name + "\n" + "Your Age: "+ Age);
		//Formating the time asleep so it rounds to the nearest tenth
		System.out.format ("Amount of sleep: : %.1f \n", Sleep_Hrs);
	}
}
