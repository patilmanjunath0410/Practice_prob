class Bike {
    int cost;
    String brand;
    String colour;

    Bike(int a, String b, String c) {
        cost = a;
        brand = b;
        colour = c;
    }

    public static void main(String[] args) {
        Bike b1 = new Bike(95000, "Royal Enfield", "Black");

        System.out.println(b1.cost);
        System.out.println(b1.brand);
        System.out.println(b1.colour);
    }
}

// class Bike {
//     int cost;
//     String brand;
//     String colour;

//     Bike(int cost, String brand, String colour) {
//         this.cost = cost;
//         this.brand = brand;
//         this.colour = colour;
//     }

//     public static void main(String[] args) {
//         Bike b1 = new Bike(95000, "Royal Enfield", "Black");

//         System.out.println(b1.cost);
//         System.out.println(b1.brand);
//         System.out.println(b1.colour);
//     }
// }