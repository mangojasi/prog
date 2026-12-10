public class Main {
    public static void main(String[] args) throws Exception {
        Frame vroomer = new CarbonFrame("vroomer", "Rot");
        Brake stopper = new RimBrake("stopper");
        Gear choochoo = new DerailleurGear("choochoo");
        Bike b1 = new RacingBike("zoomies", vroomer,stopper, choochoo);

        Frame broke = new AluFrame("Broke", "Schwarz");
        Brake movent = new DiscBrake("moven't");
        Bike b2 = new EMountainBike("meh", broke, movent, choochoo);

        Frame plen = new AluFrame("a380", "Weiss");
        Brake stasis = new DrumBrake("Stasis");
        Gear tecnologia = new HubGear("tecnologia");
        Bike b3 = new ECityBike("zoomies", plen,stasis, tecnologia);

        // print
        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);
    }
}
