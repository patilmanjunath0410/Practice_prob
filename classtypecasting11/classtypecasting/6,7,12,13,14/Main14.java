class Cola13{
    int f=10;
    void disp(){
        System.out.print("disp");
    }
}
class chung extends Cola13{
    int d=50;
}
class Main14{
    public static void main(String[] args) {
        Cola13 c1=new chung();
        c1.disp();
        System.out.println(c1.f);
        chung ch=(chung)c1;
        ch.disp();
        System.out.println(ch.f);
        System.out.println(ch.d);

    }
}