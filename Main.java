import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            s = sc.nextLine();
            try {
                System.out.println(calc(s));
            } catch (Exception e) {
                System.out.println("throws Exception");
                return;
            }
        }
    }

    static Scanner sc;
    static String s;

    public static String calc(String i) throws Exception {
        String[] a = i.split(" ");
        if (a.length != 3) throw new Exception();
        int x = Integer.parseInt(a[0]);
        int y = Integer.parseInt(a[2]);
        if (x < 1 || x > 10 || y < 1 || y > 10) throw new Exception();
        if (a[1].equals("+")) return x + y + "";
        if (a[1].equals("-")) return x - y + "";
        if (a[1].equals("*")) return x * y + "";
        if (a[1].equals("/")) return x / y + "";
        throw new Exception();
    }
}