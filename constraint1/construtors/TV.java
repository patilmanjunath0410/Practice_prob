// class TV {
//     int cost;
//     String brand;
//     String type;

//     TV(int a, String b, String c) {
//         cost = a;
//         brand = b;
//         type = c;
//     }

//     public static void main(String[] args) {
//         TV t1 = new TV(45000, "Samsung", "LED");

//         System.out.println(t1.cost);
//         System.out.println(t1.brand);
//         System.out.println(t1.type);
//     }
// }


class TV {
    int cost;
    String brand;
    String type;

    TV(int cost, String brand, String type) {
        this.cost = cost;
        this.brand = brand;
        this.type = type;
    }

    public static void main(String[] args) {
        TV t1 = new TV(45000, "Samsung", "LED");

        System.out.println(t1.cost);
        System.out.println(t1.brand);
        System.out.println(t1.type);
    }
}