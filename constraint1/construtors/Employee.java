// class Employee {
//     int empid;
//     int empsal;
//     String grade;

//     Employee(int a, int b, String c) {
//         empid = a;
//         empsal = b;
//         grade = c;
//     }

//     public static void main(String[] args) {
//         Employee e1 = new Employee(20, 45000, "B");

//         System.out.println(e1.empid);
//         System.out.println(e1.empsal);
//         System.out.println(e1.grade);
//     }
// }


class Employee {
    int empid;
    int empsal;
    String grade;

    Employee(int empid, int empsal, String grade) {
        this.empid = empid;
        this.empsal =empsal;
        this.grade = grade;
    }

    public static void main(String[] args) {
        Employee e1 = new Employee(101, 35000, "A");

        System.out.println(e1.empid);
        System.out.println(e1.empsal);
        System.out.println(e1.grade);
    }
}