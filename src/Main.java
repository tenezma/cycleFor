//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        //2
        for (int i = 10; i > 0; i--) {
            System.out.println(i);
        }
        //3
        for (int i = 0; i <= 17; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
        //4
        for (int i = -10; i <= 10; i++) {
            System.out.println(i);
        }
        //5
        for (int i = 1904; i <= 2096; i = i + 4) {
            System.out.println(i + " является високосным");
        }
        //6
        for (int i = 7; i <= 98; i = i + 7) {
            System.out.println(i);
        }
        //7
        for (int i = 1; i <= 512; i = i * 2) {
            System.out.println(i);
        }
        //8
        int deposit = 29000;
        int total = 0;
        for (int i = 1; i <= 12; i++) {
            total = total + deposit;
            System.out.println("Месяц " + i + " , сумма накоплений равна " + total + " рублей");
        }
        //9
        float deposit1 = 29000f;
        float total1 = 0f;
        for (int i = 1; i <= 12; i++) {
            total1 = total1 * 1.12f;
            total1 = total1 + deposit1;
            System.out.println("Месяц " + i + " , сумма накоплений равна " + total1 + " рублей");
        }
        //10
        for (int i = 1; i <= 10; i++) {
            System.out.println("2*" + i + "=" + 2 * i);
        }
    }
}