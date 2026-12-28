class demo10{
    double x=20.5;
    int r=10;
}
class Dum extends demo10{
    int z=10;
}
class Main12{
    public static void main(String[] args) {
        demo10 d1=new Dum();
    System.out.println(d1.x);
     System.out.println(d1.r);

    Dum d2=(Dum)d1;
    System.out.println(d2.x);
    
    System.out.println(d2.z);
    System.out.println(d2.r);

    }
}