public class Methodpara
{
	public static void main(String[] args)
	{
		triAngle(4.5F,12f);
		square(4.5F);
		rectAngle(4.5F,2f );
		parallelogram(4.5F,9f);
		trapezoid(2,5,9f);
		circle(3.147f,9f);
		eclips(3.147f, 2f,4f);
		sector(3.5f,30f);
	}
	public static void triAngle(float base,float height ){
		float area= 0.5f*base*height;
	    System.out.println("ara of Triangle is="+area);
	}
	public static void square(float a){
		float area= a*a;
	    System.out.println("ara of Square is="+area);
	}
	public static void rectAngle(float width, float height){
		float area= width*height;
	    System.out.println("ara of Rectangle is="+area);
	}
	public static void parallelogram(float base,float Vheight){
		float area= base*Vheight;
	    System.out.println("ara of Parallelogram is="+area);
	}
	public static void trapezoid(int a ,int b,float Vheight ){
		float area= 0.5f*(a+b)*Vheight;
	    System.out.println("ara of Trapezoid  is="+area);
	}
	public static void circle(float pi,float r){
		float area= pi*(r*r);
	    System.out.println("ara of Circle is="+area);
	}
	public static void eclips(float pi,float a,float b){
		float area= pi*a*b;
	    System.out.println("ara of Circle is="+area);
	}
	public static void sector(float r, float theeta){
		float area= 0.5f*(r*r)*theeta;
	    System.out.println("ara of Sector is="+area);
	}
	
	
}