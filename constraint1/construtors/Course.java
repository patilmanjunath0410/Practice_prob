// class Course {
//     String name;
//     String un_name;
//     int exam_cost;

//     Course(String a, String b, int c) {
//         name = a;
//         un_name = b;
//         exam_cost = c;
//     }

//     public static void main(String[] args) {
//         Course c1 = new Course("Computer Science", "VTU", 2500);

//         System.out.println(c1.name);
//         System.out.println(c1.un_name);
//         System.out.println(c1.exam_cost);
//     }
// }


class Course {
    String name;
    String un_name;
    int exam_cost;

    Course(String name, String un_name, int exam_cost) {
        this.name = name;
        this.un_name = un_name;
        this.exam_cost = exam_cost;
    }

    public static void main(String[] args) {
        Course c1 = new Course("Computer Science", "VTU", 2500);

        System.out.println(c1.name);
        System.out.println(c1.un_name);
        System.out.println(c1.exam_cost);
    }
}