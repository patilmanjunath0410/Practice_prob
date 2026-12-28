class Square{
	public static void square(float a){
		float area= a*a;
	   System.out.println(area);
	}
}
class Rect
{
	public static void rectAngle(float width,float height){
		float area= width*height;
	    System.out.println(area);
	}	
}
class Paral
{
	public static void parallelogram(float base,float Vheight){
		float area= base*Vheight;
	     System.out.println(area);
	}
}
class Trap
{
	public static void trapezoid(int a, int b,float Vheight){
			float area= 0.5f*(a+b)*Vheight;
	    System.out.println(area);
	}
}
class Circle
{
	public static void circle(float r){
		float pi=3.247f;
		float area= pi*(r*r);
	    System.out.println(area);
	}
}
class Eclips
{
	public static void eclips(float a,float b){
		float pi=3.147f;
		float area= pi*a*b;
	     System.out.println(area);
	}
}
class Sector
{
	public static void sector(float r,float theeta){
		float area= 0.5f*(r*r)*theeta;
	    System.out.println(area);
	}
}
class Tra
{
	public static void triAngle(float base,float height){
		float area= 0.5f*base*height;
	    System.out.println(area);
	}
}
class Sec
{
	public static void sector(float r,float theeta){
		float area= 0.5f*(r*r)*theeta;
	     System.out.println(area);
	}
}
class Mulclassp
{
	public static void main(String[] args){
		Square.square(2.3f);
		Rect.rectAngle(2f,5.4f);
		Paral.parallelogram(3f,6f);
		Trap.trapezoid(2,3,3.2f);
		Circle.circle(2f);
		Eclips.eclips(2.3f,30f);
		Tra.triAngle(3.4f,4f);
		Sec.sector(4.3f,40f);
		
	}
}