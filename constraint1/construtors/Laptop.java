class Laptop {
    String name;
    int cost;
    String brand;

    Laptop(String a, int b, String c) {
        name = a;
        cost = b;
        brand = c;
    }

    public static void main(String[] args) {
        Laptop l1 = new Laptop("IDL pad", 65000, "lenovo");

        System.out.println(l1.name);
        System.out.println(l1.cost);
        System.out.println(l1.brand);
    }
}


// class Laptop {
//     String name;
//     int cost;
//     String brand;

//     Laptop(String name, int cost, String brand) {
//         this.name = name;
//         this.cost = cost;
//         this.brand = brand;
//     }

//     public static void main(String[] args) {
//         Laptop l1 = new Laptop("IOL pad", 65000, "lenovo");

//         System.out.println(l1.name);
//         System.out.println(l1.cost);
//         System.out.println(l1.brand);
//     }
// }