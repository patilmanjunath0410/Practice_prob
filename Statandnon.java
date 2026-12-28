 public class Statandnon
{
    // Mobile
   static  String mobileCast="OBC";
   int cost;
   String mobileColor;

    // Car
   int carCost;
   static  String carModel="Swift";
   String carType;

    // School
   static  String schoolName="DPS";
   String choolGrade;
   static  int schoolStrength=800;

    // TV
  int tvCost;
  static   String tvBrand="Sony";
   String type;

    // Bike
   int bikeCost;
  static   String bikeBrand="Hero";
  String bikeColor;

    // Course
   static  String course="Java";
   String univ;
   static  int examCost=1500;

    // Laptop
    static String lapName="Inspiron";
	String lapBrand;
     static int lapCost=55000;

    // Home
   static  String homeName="Villa";
   String homeColor;
   static  int homeCost=3000000;

    // Employee
      int empId;
	  int empSal;
    static String empGrad="BTech";

    // Cloth
   static  String clothColor="Blue";
   int  clothSize;
   int clothCost;

   

    public static void main(String[] args)
    {
		Statandnon s1 = new  Statandnon();
        s1.cost=1000;
		s1.mobileColor="red";
		
		System.out.println(s1.cost);
		System.out.println(s1.mobileColor);
		System.out.println("-------------------------------------");
       
	   s1.carCost=100000;
	   s1.carType="Petrol";
	    System.out.println(s1.carCost);
		System.out.println(s1.carType);
		System.out.println(carModel);
		System.out.println("-------------------------------------");
		
       s1.tvCost=10000;
	   s1.type="abc";
	   System.out.println(s1.tvCost);
		System.out.println(s1.type);
		System.out.println(tvBrand);
		System.out.println("-------------------------------------");

    }
}