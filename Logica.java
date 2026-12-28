import java.util.Scanner;
class Logica
{
	public static void main(String[] args){
	   Scanner sc= new Scanner(System.in);
	  /* int day = sc.nextInt();
	   switch(day){
		   case 1 : System.out.println("Monday");
		           break;
		   case 2 : System.out.println("Tue");
		           break;
		   case 3 : System.out.println("Wed");
		           break;
		   case 4 : System.out.println("Thu");
		           break;
		   case 5 : System.out.println("Fri");
		           break;
		   case 6 : System.out.println("Sat");
		           break;
		   case 7 : System.out.println("Sun");
		           break;
	       default : System.out.println("Enter valid number");
	   } */
	   //IF condition 
	   //1
	/*   System.out.println("Enter  number");
	   int num=sc.nextInt();
	   if(num>=0){
		   System.out.println("It is positive number");
	   }
	  if(num%2==0){
		   System.out.println("Even number");
	   }
	   System.out.println("Even age");
	   int age = sc.nextInt();
	    if(age>18){
		   System.out.println("Eligibal for voting ");
	   }
	   if(num%5==0){
		   System.out.println("Divisibal by 5");
	   }
	   if(num%10==0){
		   System.out.println("Divisibal by 10");
	   }
	    System.out.println("Enter marks");
		int marks = sc.nextInt();
	   if(marks>90){
		   System.out.println("Secured above 90");
	   }
	   System.out.println("enter number 1");
	   System.out.println("enter number 2");
	   int num1= sc.nextInt();
	   int num2= sc.nextInt();
	   if(num1>99 && num1 <1000){
		   System.out.println("3-digit number");
	   }
	   if(num1==num2){
		   System.out.println("equal number");
	   }
	  */
	  
	  //IF-Else statement
	  System.out.println("Enter a number");
	  int a=sc.nextInt();
	  if(a%2==0){
		  System.out.println("even number");
	  }else{
		  System.out.println("odd number");
	  }
	  
	 //2
	 System.out.println("Enter a number");
	  int num=sc.nextInt();
	  if(num>=0){
		  System.out.println("positive number");
	  }else{
		  System.out.println("negative number");
	  }
	  //3
	  System.out.println("Enter age");
	  int age=sc.nextInt();
	  if(age>18){
		  System.out.println("Minor");
	  }else{
		  System.out.println("adult");
	  }
	  //4
	  System.out.println("Enter a number 1 and 2");
	  int num1=sc.nextInt();
	  int num2=sc.nextInt();
	  if(num1>num2){
		  System.out.println("Gretaer number is= "+num1);
	  }else{
		  System.out.println("Gretaer number is= "+num2);
	  }
	  //5
	  System.out.println("Enter a number");
	  int num12=sc.nextInt();
	  if(num12%2==0){
		  System.out.println("Divisibal by 2");
	  }else{
		  System.out.println("Not divisibal by 2");
	  }
	  //6
	   System.out.println("Enter  year");
	  int year=sc.nextInt();
	  if(year%100==0){
		  System.out.println("year is centure");
	  }else{
		  System.out.println("year not ceture");
	  }
	  //7
	
	  char ch='z';
	  if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
		  System.out.println("vowels");
	  }else{
		  System.out.println("Consonant");
	  }
	  //8
	  System.out.println("Enter  marks");
	  int marks=sc.nextInt();
	  if(marks>=35){
		  System.out.println("Pass");
	  }else{
		  System.out.println("Fail");
	  }
	  //9
	  System.out.println("Enter  Tempreture ");
	  int temp=sc.nextInt();
	  if(temp>=30){
		  System.out.println("Temp is hot");
	  }else{
		  System.out.println("temp is cold");
	  }
	}
}