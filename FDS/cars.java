// Tata Motors is hosting a car show in which it displays 
// all the latest models of their cars. All the cars are
// performing basic function like accelerate and brake. 
// It displays Harrier, Sierra , Tiago , etc 
// Harrier is running at the speed of 220km/h while 
// sierra is racing only at 110km/h , Tiago could barely 
// touch 100 km/hr and stops
public class cars{
    String name;
    int speed;
    void accelerate() {
        System.out.println(name+"accelerating at a speed"+speed);
    }
    void brake()
    {
        System.out.println(name+" is stopped");
    }
    public static void main(String[] args) {
        car harrier= new car();
        car sierra=new car();
        car tiago=new car();
        harrier.name = "Harrier";
        harrier.speed=220;
        sierra.name ="Sierra";
        sierra.speed=110;
        tiago.name="Tiaggo";
        tiago.speed=100;
        System.out.println(harrier.name+" is running at the speed of "+harrier.speed+ " and stops");
        System.out.println(sierra.name+" is running at the speed of "+sierra.speed+ " and stops");
        System.out.println(tiago.name+" is running at the speed of "+tiago.speed+ " and stops");
}
}