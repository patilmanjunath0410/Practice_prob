// class Home {
//     String name;
//     int cost;
//     String colour;

//     Home(String a, int b, String c) {
//         name = a;
//         cost = b;
//         colour = c;
//     }

//     public static void main(String[] args) {
//         Home h1 = new Home("Shri sidd nilaya", 5000000, "White");

//         System.out.println(h1.name);
//         System.out.println(h1.cost);
//         System.out.println(h1.colour);
//     }
// }


class Home {
    String name;
    int cost;
    String colour;

    Home(String name, int cost, String colour) {
        this.name = name;
        this.cost = cost;
        this.colour = colour;
    }

    public static void main(String[] args) {
        Home h1 = new Home("Shri sidda nilaya", 5000000, "White");

        System.out.println(h1.name);
        System.out.println(h1.cost);
        System.out.println(h1.colour);
    }
}