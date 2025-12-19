class EDSScheduler {
    public static void analyzeEDF() {
        int[] periods = {1000, 2000, 3000, 1000, 3000};
        int[] deadlines = {1000, 2000, 3000, 1500, 3500};
        int[] executionTimes = {1000, 2000, 3000, 500, 1000};

        double totalU = 0;
        for (int i = 0; i < periods.length; i++) {
            double u = (double) executionTimes[i] / Math.min(periods[i], deadlines[i]);
            totalU += u;
            System.out.println("Задача " + (i+1) + ": период=" + periods[i] +
                    ", дедлайн=" + deadlines[i] + ", U=" + u);
        }

        System.out.println("\nОбщая утилизация: " + totalU);

        if (totalU <= 1.0) {
            System.out.println("EDF гарантирует выполнимость");
        } else {
            System.out.println("Невыполнимо при EDF");
        }

        System.out.println("\nРекомендуемые дедлайны:");
        System.out.println("Деталь A: 1.0 сек");
        System.out.println("Деталь B: 2.0 сек");
        System.out.println("Деталь C: 3.0 сек");
        System.out.println("Модуль: 1.5 сек");
        System.out.println("Изделие: 3.5 сек");
    }
}