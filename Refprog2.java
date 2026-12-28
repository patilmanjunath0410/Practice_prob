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
class Refprog2
{
	public static void main(String[] args){
	Square m1 =	new	Square();
	m1.square(2.3f);
	Rect m2 =	new	Rect();
	m2.rectAngle(2f,5.4f);
	Paral m3 =	new	Paral();
	m3.parallelogram(3f,6f);
	Trap m4	=new	Trap();
	m4.trapezoid(2,3,3.2f);
	Circle m5 =	new	Circle();
	m5.circle(2f);
	Eclips m6 =	new	Eclips();
	m6.eclips(2.3f,30f);
	Tra m7	=new	Tra();
	m7.triAngle(3.4f,4f);
	Sec m8 =	new	Sec();
	m8.sector(4.3f,40f);
		
	}
}