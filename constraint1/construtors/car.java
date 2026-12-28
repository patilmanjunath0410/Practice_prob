// class car {
//     int cost;
//     String modelName;
//     String type;

//     car(int a, String b, String c) {
//         cost = a;
//         modelName = b;
//         type = c;
//     }
//     public static void main(String[] args) {
//         car c1 = new car(800000, "Swift", "petrol");
//         System.out.println(c1.cost);
//         System.out.println(c1.modelName);
//         System.out.println(c1.type);
//     }
// }


class car {
    int cost;
    String modelName;
    String type;

    car(int cost, String modelName, String type) {
        this.cost = cost;
        this.modelName = modelName;
        this.type = type;
    }

    public static void main(String[] args) {
        car c1 = new car(800000, "Swift", "petrol");

        System.out.println(c1.cost);
        System.out.println(c1.modelName);
        System.out.println(c1.type);
    }
}
        