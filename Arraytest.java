class Arraytest
{
	public static void main(String[] args){
		int[] arr = new int[3];
		arr[0]=21;
		arr[1]=22;
		arr[2]=23;
		for(int i = 0; i< arr.length; i++){
			System.out.println(arr[i]);
		}
		//double
		double[] arr1 = new double[3];
		arr1[0]=21.1d;
		arr1[1]=22.1d;
		arr1[2]=23.1d;
		for(int i = 0; i< arr1.length; i++){
			System.out.println(arr1[i]);
		}
		//char
		char[] arr2 = new char[3];
		arr2[0]='A';
		arr2[1]='B';
		arr2[2]='C';
		for(int i = 0; i< arr2.length; i++){
			System.out.println(arr2[i]);
		}
		//without new
		char[] a ={'A','B','C'};
		for(int i = 0; i<a.length; i++){
			System.out.println(a[i]);
		}
		double[] b ={1.1d,2.2d,3.3d};
		for(int i = 0; i< b.length; i++){
			System.out.println(b[i]);
		}
		int[] c ={1,2,3};
		for(int i = 0; i< c.length; i++){
			System.out.println(c[i]);
		}
		
	}
}