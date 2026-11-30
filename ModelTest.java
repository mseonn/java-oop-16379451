package story;
import java.util.Random;
import java.util.ArrayList;
public final class ModelTest {
    private static int count;
    private static void check(boolean ok, String message) {
        count++; if (!ok) throw new AssertionError(message);
    }
    public static void main(String[] args) throws Exception {
        Tub tub = new Tub("t", new Environment(true,true,9,8),100,10);
        check(tub.leak(200)==90 && tub.water()==100,"capacity clamp");
        check(tub.drain(150)==100 && tub.water()==0,"drain clamp");
        tub.leak(60);
        Pump broken=new Pump("p",28,1);
        try { broken.drain(tub,new Random(1)); throw new AssertionError("missing checked exception"); }
        catch(PumpFailureException ex) { check(tub.water()==60 && broken.failures()==1 && ex.getMessage().contains("Насос"),"failure atomicity"); }
        Pump good=new Pump("g",100,0);
        check(good.drain(tub,new Random(1))==60 && tub.water()==0,"pump limited by available water");
        Disk disk=new Disk("d"); Shaft shaft=new Shaft("s",disk); Lever lever=new Lever("l",shaft);
        lever.push(20); check(shaft.turns()==2 && disk.turns()==2,"mechanical propagation");
        int hash=tub.hashCode(); tub.leak(20);
        check(hash==tub.hashCode() && tub.equals(new Tub("t",tub.environment(),100,0)),"stable identity");
        check(!tub.equals(disk) && !tub.equals(null),"equality types");
        try { tub.drain(-1); throw new AssertionError("missing unchecked exception"); }
        catch(IllegalArgumentException ex) { check(tub.water()==20,"invalid drain preserves state"); }
        ArrayList<String> a=new ArrayList<>(), b=new ArrayList<>(), dry=new ArrayList<>();
        Simulation sim=new Simulation(); sim.run(42,8,"normal",a::add); sim.run(42,8,"normal",b::add); sim.run(42,8,"dry",dry::add);
        check(a.equals(b),"seed reproducibility"); check(!a.equals(dry),"scenario variation");
        Worker worker=new Worker("w","Test",0); tub.leak(100);
        for(int i=0;i<100;i++) worker.act(tub,lever,broken,new Random(i),s->{});
        check(worker.health()>=0 && worker.health()<=100 && worker.fatigue()>=0 && worker.fatigue()<=100,"state bounds");
        check(worker.illness()!=Illness.HEALTHY,"cold water affects health");
        System.out.println("PASS: " + count + " checks");
    }
}
