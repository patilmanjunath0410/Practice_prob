 public class Globalvar
{
    // Mobile
   static  String mobileCast="OBC", mobileModel="Samsung A14", mobileColor="Black";

    // Car
   static  int carCost=800000;
   static  String carModel="Swift", carType="Petrol";

    // School
   static  String schoolName="DPS", schoolGrade="A";
   static  int schoolStrength=800;

    // TV
  static   int tvCost=25000;
  static   String tvBrand="Sony", tvType="LED";

    // Bike
   static  int bikeCost=90000;
  static   String bikeBrand="Hero", bikeColor="Red";

    // Course
   static  String course="Java", univ="VTU";
   static  int examCost=1500;

    // Laptop
    static String lapName="Inspiron", lapBrand="Dell";
     static int lapCost=55000;

    // Home
   static  String homeName="Villa", homeColor="White";
   static  int homeCost=3000000;

    // Employee
     static int empId=101, empSal=30000;
    static String empGrad="BTech";

    // Cloth
   static  String clothColor="Blue", clothSize="L";
   static  int clothCost=1000;

   

    public static void main(String[] args)
    {
        System.out.println("Mobile: "+mobileModel+" "+mobileColor+" "+mobileCast);
		System.out.println("-------------------------------------");
        System.out.println("Car: "+carModel+" "+carType+" "+carCost);
        System.out.println("School: "+schoolName+" "+schoolGrade+" "+schoolStrength);
		System.out.println("-------------------------------------");
        System.out.println("TV: "+tvBrand+" "+tvType+" "+tvCost);
		System.out.println("-------------------------------------");
        System.out.println("Bike: "+bikeBrand+" "+bikeColor+" "+bikeCost);
		System.out.println("-------------------------------------");
        System.out.println("Course: "+course+" "+univ+" "+examCost);
		System.out.println("-------------------------------------");
        System.out.println("Laptop: "+lapBrand+" "+lapName+" "+lapCost);
		System.out.println("-------------------------------------");
        System.out.println("Home: "+homeName+" "+homeColor+" "+homeCost);
		System.out.println("-------------------------------------");
        System.out.println("Employee: "+empId+" "+empGrad+" "+empSal);
		System.out.println("-------------------------------------");
        System.out.println("Cloth: "+clothColor+" "+clothSize+" "+clothCost);
		System.out.println("-------------------------------------");
    }
}