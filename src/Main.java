//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {


    public static final int MARATHON_DISTANCE = 42195;
    public static final int STEP = 500;

    public static void main(String[] args) {

        // --- Задание 1: Пятницы ---
        int firstFriday = 1;
        System.out.println("--- Задание 1: Отчеты по пятницам ---");
        for (int day = 1; day <= 31; day++) {
            if ((day - firstFriday) % 7 == 0 && day >= firstFriday) {
                System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
            }
        }
        System.out.println();


        // --- Задание 2: Марафон (do-while) ---
        System.out.println("--- Задание 2: Версия do-while (Марафон) ---");
        int distanceCovered_doWhile = 0;
        do {
            int distanceRemaining = MARATHON_DISTANCE - distanceCovered_doWhile;
            System.out.println("Держитесь! Осталось " + distanceRemaining + " метров.");
            distanceCovered_doWhile += STEP;
        } while (distanceCovered_doWhile < MARATHON_DISTANCE);
        System.out.println("🎉 Финиш do-while достигнут!\n");

        // --- Задание 2: Марафон (for) ---
        System.out.println("--- Задание 2: Версия for (Марафон) ---");
        for (int distanceCovered_for = 0; distanceCovered_for < MARATHON_DISTANCE; distanceCovered_for += STEP) {
            int distanceRemaining = MARATHON_DISTANCE - distanceCovered_for;
            System.out.println("Держитесь! Осталось " + distanceRemaining + " метров.");
        }
        System.out.println("🎉 Финиш for достигнут!\n");


        // --- Задание 3: Парковка (while) ---
        final int DAILY_COST = 100;
        System.out.println("--- Задание 3: Версия while (Парковка) ---");
        int budgetWhile = 750;
        int dayWhile = 0;
        while (budgetWhile >= 0) {
            dayWhile++;
            if (dayWhile % 5 == 0) {
                continue;
            }
            if (budgetWhile < DAILY_COST) {
                break;
            }
            budgetWhile -= DAILY_COST;
        }
        System.out.println("Бюджета хватит на " + (dayWhile - 1) + " дней.\n");

        // --- Задание 3: Парковка (for) ---
        System.out.println("--- Задание 3: Версия for (Парковка) ---");
        int budgetFor = 750;
        int dayFor = 0;
        for (dayFor = 1; budgetFor >= 0; dayFor++) {
            if (dayFor % 5 == 0) {
                continue;
            }
            if (budgetFor < DAILY_COST) {
                break;
            }
            budgetFor -= DAILY_COST;
        }
        System.out.println("Бюджета хватит на " + (dayFor - 1) + " дней.\n");


        // --- Задание 4: Накопления ---
        final double GOAL = 12000000.0;
        final int MONTHLY_CONTRIBUTION = 15000;
        final double SEMI_ANNUAL_RATE = 0.07;
        int month = 0;
        double total = 0.0;
        System.out.println("--- Задание 4: Расчет накоплений (Цель: " + (int) GOAL + " ₽) ---");
        while (true) {
            month++;
            total += MONTHLY_CONTRIBUTION;
            if (month % 6 == 0) {
                double interest = total * SEMI_ANNUAL_RATE;
                total += interest;
                System.out.printf("Месяц %d. Сумма: %.2f ₽\n", month, total);
            } else {
                System.out.printf("Месяц %d. Сумма: %.2f ₽\n", month, total);
            }

            if (total >= GOAL) {
                System.out.println("\n✅ Накопление завершено!");
                System.out.println("Потребовалось месяцев: " + month);
                break;
            }
        }
        System.out.println();


        // --- Задание 5: Умная зарядка ---
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        final int MAX_OVERHEATS = 3;
        System.out.println("--- Задание 5: Умная зарядка ---");
        while (charge < 100 && overheats <= MAX_OVERHEATS) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                if (overheats > MAX_OVERHEATS) {
                    System.out.


                            println("❗️ Достигнуто максимальное число перегревов.");
                    break;
                }
                System.out.println("🔥 Минута " + minute + ": Перегрев! Зарядка прерывается на 2 минуты.");
                minute += 2;
                continue;
            }
            charge += 2;
        }
        System.out.println("--- Конец зарядки ---");
        if (overheats > MAX_OVERHEATS) {
            System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
        } else {
            System.out.println("✅ Успешное завершение. Заряд: " + charge + "%");
        }
        System.out.println("Общее время зарядки составило " + (minute - 1) + " минут.");
    }
}