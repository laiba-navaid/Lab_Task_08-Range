// Program.java
public class Program {
    public void run() {
        Range r1 = new Range(5);             // 0,1,2,3,4
        Range r2 = new Range(2, 7);          // 2,3,4,5,6
        Range r3 = new Range(1, 10, 2);      // 1,3,5,7,9

        System.out.println("Range 1: " + r1);
        System.out.println("Range 2: " + r2);
        System.out.println("Range 3: " + r3);

        System.out.println("r3 length: " + r3.length());
        System.out.println("r3[2] = " + r3.get(2));
    }
}