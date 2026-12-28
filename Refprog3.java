class Square{
	public float square(float a){
		float area= a*a;
		return area;
	   
	}
}
class Rect
{
	 public float floatrectAngle(float width,float height){
		float area= width*height;
		return area;
	}	
}
class Paral
{
	 public float parallelogram(float base,float Vheight){
		float area= base*Vheight;
	    return area;
	}
}
class Trap
{
	public float trapezoid(int a, int b,float Vheight){
			float area= 0.5f*(a+b)*Vheight;
	    return area;
	}
}
class Circle
{
	 public float circle(float r){
		float pi=3.247f;
		float area= pi*(r*r);
	    return area ;
	}
}
class Eclips
{
	public float eclips(float a,float b){
		float pi=3.147f;
		float area= pi*a*b;
	    return area;
	}
}
class Sector
{
	public float sector(float r,float theeta){
		float area= 0.5f*(r*r)*theeta;
	   return area ;
	}
}
class Tra
{
	public float triAngle(float base,float height){
		float area= 0.5f*base*height;
	   return area;
	}
}
class Sec
{
	 public float sector(float r,float theeta){
		float area= 0.5f*(r*r)*theeta;
	    return area;
	}
}
class Refprog3
{
	public static void main(String[] args){
	Square m1 =	new	Square();
	System.out.println(m1.square(2.3f));
	Rect m2 =	new	Rect();
	System.out.println(m2.floatrectAngle(2f,5.4f));
	Paral m3 =	new	Paral();
	System.out.println(m3.parallelogram(3f,6f));
	Trap m4	=new	Trap();
	System.out.println(m4.trapezoid(2,3,3.2f));
	Circle m5 =	new	Circle();
	System.out.println(m5.circle(2f));
	Eclips m6 =	new	Eclips();
	System.out.println(m6.eclips(2.3f,30f));
	Tra m7	=new	Tra();
	System.out.println(m7.triAngle(3.4f,4f));
	Sec m8 =	new	Sec();
	System.out.println(m8.sector(4.3f,40f));
		
	}
}