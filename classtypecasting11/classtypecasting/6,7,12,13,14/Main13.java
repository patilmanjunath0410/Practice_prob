class Sample21{
    void co(){
        System.out.println("co");
    }
    int r=50;
}
class Hahoha extends Sample21{
    void disp(){
        System.out.println("disp");
    }
}
public class Main13 {
    public static void main(String[] args) {
        Sample21 s1=new Hahoha();
        s1.co();

        Hahoha h1=(Hahoha)s1;
        h1.co();
        h1.disp();
    }
    
}
