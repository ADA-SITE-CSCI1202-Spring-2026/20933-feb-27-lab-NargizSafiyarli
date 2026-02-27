package Exercise8;

public class Main {
    public static void main(String[] args) {
        Teacher t1 = new Teacher(
                "Nargiz", "Safiyarli", "Female", "Computer Science",
                new String[]{"Ordinary Differential Equations", "Intro to Computer Networks"}
        );
        Teacher t2 = new Teacher(
                "Nargiz", "Safiyarli", "Female", "Computer Science",
                new String[]{"Ordinary Differential Equations", "Intro to Computer Networks"}
        );
        Teacher t3 = new Teacher(
                "Nargiz", "Safiyarli", "Female", "Mathematics",
                new String[]{"Calculus"}
        );
        System.out.println( t1.equals(t2));
        System.out.println( t1.equals(t3));
    }
}