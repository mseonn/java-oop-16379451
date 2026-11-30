package story;
public final class Main {
    private Main() { }
    public static void main(String[] args) {
        try {
            if (args.length > 3) throw new IllegalArgumentException("Слишком много аргументов");
            long seed = args.length > 0 ? Long.parseLong(args[0]) : 42;
            int rounds = args.length > 1 ? Integer.parseInt(args[1]) : 8;
            String mode = args.length > 2 ? args[2] : "normal";
            new Simulation().run(seed, rounds, mode, System.out::println);
        } catch (IllegalArgumentException ex) {
            System.err.println("Ошибка параметров: " + ex.getMessage());
            System.err.println("Запуск: java -jar story.jar [seed] [шаги 1..100] [normal|dry|flood]");
            System.exit(2);
        }
    }
}
