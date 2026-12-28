class Square{
	 void square(float a){
		float area= a*a;
	   System.out.println(area);
	}
}
class Rect
{
	 void rectAngle(float width,float height){
		float area= width*height;
	    System.out.println(area);
	}	
}
class Paral
{
	 void parallelogram(float base,float Vheight){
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
	 void circle(float r){
		float pi=3.247f;
		float area= pi*(r*r);
	    System.out.println(area);
	}
}
class Eclips
{
	 void eclips(float a,float b){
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
	 void sector(float r,float theeta){
		float area= 0.5f*(r*r)*theeta;
	     System.out.println(area);
	}
}
class Classnonstapara
{
	public static void main(String[] args){
	new	Square().square(2.3f);
	new	Rect().rectAngle(2f,5.4f);
	new	Paral().parallelogram(3f,6f);
	new	Trap().trapezoid(2,3,3.2f);
	new	Circle().circle(2f);
	new	Eclips().eclips(2.3f,30f);
	new	Tra().triAngle(3.4f,4f);
	new	Sec().sector(4.3f,40f);
		
	}
}