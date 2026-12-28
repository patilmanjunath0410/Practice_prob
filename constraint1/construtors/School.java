// class School {
//     String name;
//     char grade;
//     int strength;

//     School(String a, char b, int c) {
//         name = a;
//         grade = b;
//         strength = c;
//     }

//     public static void main(String[] args) {
//         School s1 = new School("aradhana", 'A', 1000);

//         System.out.println(s1.name);
//         System.out.println(s1.grade);
//         System.out.println(s1.strength);
//     }
// }



class School {
    String name;
    char grade;
    int strength;

    School(String name, char grade, int strength) {
        this.name = name;
        this.grade = grade;
        this.strength = strength;
    }

    public static void main(String[] args) {
        School s1 = new School("aradhana", 'A', 1200);

        System.out.println(s1.name);
        System.out.println(s1.grade);
        System.out.println(s1.strength);
    }
}