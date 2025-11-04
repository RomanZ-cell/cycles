public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println("i = " + i);
        }
        System.out.println("Задача 2");
        for (int i = 10; i >= 1; i--) {
            System.out.println("i = " + i);

        }
        System.out.println("Задача 3");
        for (int i = 0; i < 17; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
        System.out.println("Задача 4");
        for (int i = 10; i >= -10; i-- ) {
            System.out.print(" "+ i);
        }
        System.out.println();
        System.out.println("Задача 5");
        for (int year = 1904; year <= 2096; year+=4) {
            System.out.println(year + " год является високосным");
        }
        System.out.println("Задача 6");
        for (int i = 7; i <= 98; i +=7) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Задача 7");
        for(int i = 1; i <= 512; i *=2) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.println("Задача 8");
        int salary = 29000;
        int total = 0;
        for(int month = 1; month <= 12; month++){
            total += salary;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + total + " рублей");
        }

        System.out.println("Задача 9");
        total = 0;
        double percent = 1D/100;
        for(int month = 1; month <= 12; month++) {
            total += salary;
            total = (int) (total * (1 + percent));
            System.out.println("Месяц " + month + ", сумма накоплений равна " + total + " рублей");
        }

        System.out.println("Задача 10");
        for(int numberTwo = 1; numberTwo <=10; numberTwo++) {
            System.out.printf("%d x %d = %d%n", 2, numberTwo, 2 * numberTwo);
        }

    }

}