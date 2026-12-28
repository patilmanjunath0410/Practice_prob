class Cloth {
    String colour;
    int cost;
    String size;

    Cloth(String a, int b, String c) {
        colour = a;
        cost = b;
        size = c;
    }

    public static void main(String[] args) {
        Cloth c1 = new Cloth("Blue", 1200, "M");

        System.out.println(c1.colour);
        System.out.println(c1.cost);
        System.out.println(c1.size);
    }
}


// class Cloth {
//     String colour;
//     int cost;
//     String size;

//     Cloth(String colour, int cost, String size) {
//         this.colour = colour;
//         this.cost = cost;
//         this.size = size;
//     }

//     public static void main(String[] args) {
//         Cloth c1 = new Cloth("Blue", 1200, "M");

//         System.out.println(c1.colour);
//         System.out.println(c1.cost);
//         System.out.println(c1.size);
//     }
// }