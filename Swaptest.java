class Swaptest
{
	public static void swap(int a , int b){
		int  temp = a;
		a = b;
		b = temp;
		System.out.println("Swapped value of a= " +a);
		System.out.println("Swapped value of b= " +b);
		System.out.println("------------");
	}
	public static void swaptemp(int a , int b){
		a = a + b;
		b = a - b;
		a  = a - b;
		System.out.println("Swapped value of a= " +a);
		System.out.println("Swapped value of b= " +b);
		System.out.println("------------");
	}
	public static void main(String[] args){
		swap(10,20);
		swaptemp(22,15);
	}
}