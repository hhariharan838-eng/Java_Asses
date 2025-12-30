package java_basis;

import java.util.Scanner;

public class LEARN {

	public static void main(String[] arg) {
		//PASS or FAIL
		Scanner n1=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=n1.nextInt();
		if (num>=40) {
			System.out.println("PASS");
		}else {
			System.out.println("FAIL");
		}
		
		//ODD or EVEN
		Scanner n2=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num1=n2.nextInt();
		if(num1%2==0) {
			System.out.println("EVEN");
		}else {
			System.out.println("ODD");
		}
		
		//userName and Password

        String correctUsername = "admin";
        String correctPassword = "1234";

        Scanner st = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = st.nextLine();

        System.out.print("Enter Password: ");
        String password = st.nextLine();

       
        if (username.equals(correctUsername) && password.equals(correctPassword)) {
            System.out.println("Login Successful");
        } else {
            System.out.println("Invalid Credentials");
        }
        
        //Age Program
        Scanner n3=new Scanner(System.in);
        System.out.println("Enter your age:");
        int age=n3.nextInt();
        if(age<13) {
        	System.out.println("Child");
        }else if(age<20) {
        	System.out.println("Teenager");
        }else if(age<60){
        	System.out.println("Adult");
        }else {
        	System.out.println("Senior Citizen");
        }
        
        //Password length check
        Scanner le=new Scanner(System.in);
        System.out.println("Enter a password:");
        String pass=le.nextLine();
        if(pass.length()<8) {
        	System.out.println("Weak password");
        }else {
        	System.out.println("Strong password");
        }
				
	}

}
