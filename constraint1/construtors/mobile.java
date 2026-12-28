// class mobile{
//     int cost;
//     String name;
//     String colour;
//     mobile(int a,String b,String c){
//         cost=a;
//         name=b;
//         colour=c;
//     }
//     public static void main(String[] args){
//         mobile m1=new mobile(2000,"redmi","white");
//         System.out.println(m1.cost);
//         System.out.println(m1.name);
//         System.out.println(m1.colour);
//     }
// }


class mobile{
    int cost;
    String name;
    String colour;
    mobile(int cost,String name,String colour){
        this.cost=cost;
        this.name=name;
        this.colour=colour;
    }
    public static void main(String[] args){
        mobile m1=new mobile(2000,"redmi","white");
        System.out.println(m1.cost);
        System.out.println(m1.name);
        System.out.println(m1.colour);
    }
}

