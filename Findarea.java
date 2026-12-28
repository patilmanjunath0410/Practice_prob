public class Findarea
{
	public static void main(String[] args)
	{
		triAngle();
		square();
		rectAngle();
		parallelogram();
		trapezoid();
		circle();
		eclips();
		sector();
	}
	public static void triAngle(){
		float base=24.5F;
		float height=12f;
		float area= 0.5f*base*height;
	    System.out.println("ara of Triangle is="+area);
	}
	public static void square(){
		float a=4.5F;
		float area= a*a;
	    System.out.println("ara of Square is="+area);
	}
	public static void rectAngle(){
		float width=4.5F;
		float height=12f;
		float area= width*height;
	    System.out.println("ara of Rectangle is="+area);
	}
	public static void parallelogram(){
		float base=4.5F;
		float Vheight=9f;
		float area= base*Vheight;
	    System.out.println("ara of Parallelogram is="+area);
	}
	public static void trapezoid(){
		int a = 2;
		int b=5;
		float Vheight=9f;
		float area= 0.5f*(a+b)*Vheight;
	    System.out.println("ara of Trapezoid  is="+area);
	}
	public static void circle(){
		float pi= 3.147f;
		float r=9f;
		float area= pi*(r*r);
	    System.out.println("ara of Circle is="+area);
	}
	public static void eclips(){
		float pi= 3.147f;
		float a=2f;
		float b=4f;
		float area= pi*a*b;
	    System.out.println("ara of Circle is="+area);
	}
	public static void sector(){
		float r= 3.147f;
        float theeta=30f;
		float area= 0.5f*(r*r)*theeta;
	    System.out.println("ara of Sector is="+area);
	}
	
	
}