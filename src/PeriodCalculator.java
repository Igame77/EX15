class PeriodCalculator {
    public static void calculateSchedule() {
        double T1 = 1.0;
        double T2 = 2.0;
        double T3 = 3.0;
        double Tmodule = 0.5;
        double Tproduct = 1.0;

        double U1 = T1 / 1.0;
        double U2 = T2 / 2.0;
        double U3 = T3 / 3.0;
        double Umodule = Tmodule / 1.0;
        double Uproduct = Tproduct / 3.0;

        double totalUtilization = U1 + U2 + U3 + Umodule + Uproduct;

        System.out.println("Загрузка процессора:");
        System.out.println("Деталь A: " + U1);
        System.out.println("Деталь B: " + U2);
        System.out.println("Деталь C: " + U3);
        System.out.println("Модуль AB: " + Umodule);
        System.out.println("Изделие: " + Uproduct);
        System.out.println("Общая загрузка: " + totalUtilization);

        if (totalUtilization <= 1.0) {
            System.out.println("План выполним по критерию: U <= 1");
        } else {
            System.out.println("План невыполним, требуется оптимизация");
        }

        System.out.println("\nРекомендуемые периоды:");
        System.out.println("Производство A: каждые 1 сек");
        System.out.println("Производство B: каждые 2 сек");
        System.out.println("Производство C: каждые 3 сек");
        System.out.println("Сборка модуля: каждые 1 сек");
        System.out.println("Сборка изделия: каждые 3 сек");
    }
}