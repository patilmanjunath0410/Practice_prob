public class Methreturn
{
	public static void main(String[] args)
	{
		System.out.println(triAngle(4.5F,12f));
		System.out.println(square(4.5F));
		System.out.println(rectAngle(4.5F,2f ));
		System.out.println(parallelogram(4.5F,9f));
		System.out.println(trapezoid(2,5,9f));
		System.out.println(circle(3.147f,9f));
		System.out.println(eclips(3.147f, 2f,4f));
		System.out.println(sector(3.5f,30f));
	}
	public static float triAngle(float base,float height ){
		float area= 0.5f*base*height;
	    return area;
	}
	public static float square(float a){
		float area= a*a;
	    return area;
	}
	public static float rectAngle(float width, float height){
		float area= width*height;
	    return area;
	}
	public static float parallelogram(float base,float Vheight){
		float area= base*Vheight;
	    return area;
	}
	public static float trapezoid(int a ,int b,float Vheight ){
		float area= 0.5f*(a+b)*Vheight;
	    return area;
	}
	public static float circle(float pi,float r){
		float area= pi*(r*r);
	    return area;
	}
	public static float eclips(float pi,float a,float b){
		float area= pi*a*b;
	    return area;
	}
	public static float sector(float r, float theeta){
		float area= 0.5f*(r*r)*theeta;
	    return area;
	}
	
	
}