class Sample2{
    void co(){
        System.out.println("co");
    }
}
class Guley extends Sample2{
    void disp(){
        System.out.println("Disp");
    }
}
class Main6{
    public static void main(String[] args) {
        Sample2 s2=new Guley();
        s2.co();

        Guley g1=(Guley)s2;
        g1.co();
        g1.disp();

    }
}
