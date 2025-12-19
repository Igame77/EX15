class RMSScheduler {
    public static void analyzeRM() {
        int[] periods = {1000, 2000, 3000, 1000, 3000};
        int[] executionTimes = {1000, 2000, 3000, 500, 1000};

        for (int i = 0; i < periods.length; i++) {
            double utilization = (double) executionTimes[i] / periods[i];
            System.out.println("Задача " + (i+1) + ": период=" + periods[i] +
                    "мс, время=" + executionTimes[i] + "мс, U=" + utilization);
        }

        double n = periods.length;
        double bound = n * (Math.pow(2, 1.0/n) - 1);

        System.out.println("\nКритерий RM: n*(2^(1/n)-1) = " + bound);

        double totalU = 0;
        for (int i = 0; i < periods.length; i++) {
            totalU += (double) executionTimes[i] / periods[i];
        }

        System.out.println("Суммарная утилизация: " + totalU);

        if (totalU <= bound) {
            System.out.println("RM гарантирует выполнимость");
        } else if (totalU <= 1.0) {
            System.out.println("Может быть выполнимо, требуется проверка");
        } else {
            System.out.println("Невыполнимо");
        }
    }
}