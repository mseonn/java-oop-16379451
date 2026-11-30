package story;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
public final class Simulation {
    public void run(long seed, int rounds, String mode, Consumer<String> log) {
        if (rounds < 1 || rounds > 100) throw new IllegalArgumentException("Число шагов: от 1 до 100");
        if (!List.of("normal", "dry", "flood").contains(mode)) throw new IllegalArgumentException("Режим: normal, dry или flood");
        Random random = new Random(seed);
        boolean dry = mode.equals("dry"), flood = mode.equals("flood");
        Environment env = new Environment(!dry, true, dry ? 2 : 9, dry ? 20 : 8);
        Tub tub = new Tub("tub-1", env, 100, flood ? 65 : 10);
        Disk disk = new Disk("disk-1");
        Shaft shaft = new Shaft("shaft-1", disk);
        Lever lever = new Lever("lever-1", shaft);
        Pump pump = new Pump("pump-1", 28, flood ? 1 : 0.2);
        ArrayList<Person> workers = new ArrayList<>();
        workers.add(new Worker("worker-1", "Первый крутильщик", random.nextInt(10)));
        workers.add(new Worker("worker-2", "Второй крутильщик", random.nextInt(10)));
        log.accept("Вариант 16379451. seed=" + seed + ", режим=" + mode);
        log.accept("В круглой лохани работают два крутильщика. " + env);
        for (int round = 1; round <= rounds; round++) {
            double added = tub.leak(dry ? 0 : (flood ? 25 : 12 + random.nextInt(14)));
            log.accept("Шаг " + round + ": через щели поступило " + added + " л. " + tub);
            for (Person person : workers) person.act(tub, lever, pump, random, log);
        }
        log.accept("Итог: " + tub + "; " + disk + "; " + pump);
    }
}
