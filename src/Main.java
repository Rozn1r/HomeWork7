//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Main {
    public static void main(String[] args) {

        // Задание 1: Пятницы месяца
        System.out.println("=== Задание 1: Пятницы месяца ===");
        int firstFriday = 3; // Первая пятница 3-го числа

        for (int day = 1; day <= 31; day++) {
            if ((day - firstFriday) % 7 == 0) {
                System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
            }
        }
        System.out.println();

        // Задание 2: Марафон - версия 1 (do-while)
        System.out.println("=== Задание 2: Марафон (do-while) ===");
        int distance1 = 0;
        do {
            int remaining = 42195 - distance1;
            System.out.println("Держитесь! Осталось " + remaining + " метров");
            distance1 += 500;
        } while (distance1 <= 42195);
        System.out.println();

        // Задание 2: Марафон - версия 2 (for)
        System.out.println("=== Задание 2: Марафон (for) ===");
        for (int distance2 = 0; distance2 <= 42195; distance2 += 500) {
            int remaining = 42195 - distance2;
            System.out.println("Держитесь! Осталось " + remaining + " метров");
        }
        System.out.println();

        // Задание 3: Парковка - версия 1 (while)
        System.out.println("=== Задание 3: Парковка (while) ===");
        int budget1 = 1000;
        int days1 = 0;
        int currentDay1 = 1;

        while (budget1 >= 100) {
            if (currentDay1 % 5 == 0) {
                currentDay1++;
                continue;
            }
            budget1 -= 100;
            days1++;
            currentDay1++;
        }
        System.out.println("На бюджет 1000 рублей можно оставить машину на " + days1 + " дней");

        // Задание 3: Парковка - версия 2 (for)
        System.out.println("=== Задание 3: Парковка (for) ===");
        int budget2 = 1000;
        int days2 = 0;

        for (int currentDay2 = 1; budget2 >= 100; currentDay2++) {
            if (currentDay2 % 5 == 0) {
                continue;
            }
            budget2 -= 100;
            days2++;
        }
        System.out.println("На бюджет 1000 рублей можно оставить машину на " + days2 + " дней");
        System.out.println();

        // Задание 4: Накопления
        System.out.println("=== Задание 4: Накопления ===");
        int month = 0;
        double total = 0;

        while (true) {
            month++;
            total += 15000;

            if (month % 6 == 0) {
                total += total * 0.07;
            }

            System.out.println("Месяц " + month + ", сумма: " + String.format("%.2f", total) + " рублей");

            if (total >= 12000000) {
                break;
            }
        }
        System.out.println("Потребовалось месяцев: " + month);
        System.out.println();

        // Задание 5: Умная зарядка
        System.out.println("=== Задание 5: Умная зарядка ===");
        int charge = 20;
        int minute = 0;
        int overheats = 0;

        while (charge < 100 && overheats <= 3) {
            minute++;

            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Перегрев! Пропускаем 2 минуты зарядки");
                minute += 2; // Пропускаем 2 минуты
                continue;
            }

            charge += 2;
            System.out.println("Минута " + minute + ": заряд " + charge + "%");

            if (overheats >= 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                break;
            }
        }

        System.out.println("Время зарядки составило " + minute + " минут");
    }
}