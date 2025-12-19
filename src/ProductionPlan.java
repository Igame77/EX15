class ProductionPlan {
    public static void main(String[] args) {
        System.out.println("=== Анализ производственной линии ===");

        System.out.println("\n1. Расчет загрузки:");
        PeriodCalculator.calculateSchedule();

        System.out.println("\n2. Анализ Rate Monotonic:");
        RMSScheduler.analyzeRM();

        System.out.println("\n3. Анализ Earliest Deadline First:");
        EDSScheduler.analyzeEDF();

        System.out.println("\n4. Оптимальный план производства:");
        System.out.println("• Старт производства A: t=0, период=1с");
        System.out.println("• Старт производства B: t=0, период=2с");
        System.out.println("• Старт производства C: t=0, период=3с");
        System.out.println("• Сборка модулей: t=1с, период=1с");
        System.out.println("• Сборка изделий: t=3с, период=3с");
        System.out.println("• Пропускная способность: 20 изделий/мин");
    }
}