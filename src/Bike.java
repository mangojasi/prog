

abstract class Frame { // Oberklasse für alle Rahmen

    String name; // Name des Rahmens
    String colour; // Fabre des Rahmens
    public Frame(String name, String colour) {
        this.name = name;
        this.colour = colour;
    }

    @Override
    public abstract String toString();
}

class CarbonFrame extends Frame {
    public CarbonFrame(String name, String colour) {
        super(name, colour);
    }

    public String toString() {
        return "(" + name + ", " + colour + ", Carbon-Rahmen)";
    }

}

class AluFrame extends Frame {
    public AluFrame(String name, String colour) {
        super(name, colour);
    }

    public String toString() {
        return "(" + name + ", " + colour + ", Alurahmen)";
    }

}


abstract class Brake { // Oberklasse für alle Bremsen

    String name; // Name der Bremsen
    public Brake(String name) {
        this.name = name;
    }

    @Override
    public abstract String toString();
}

class RimBrake extends Brake {
    public RimBrake(String name) {
        super(name);
    }

    public String toString(){
        return "(" + name + ", Felgenbremsen)";
    }

}

class DiscBrake extends Brake {
    public DiscBrake(String name) {
        super(name);
    }

    public String toString() {
        return "(" + name + ", Scheibenbremsen)";
    }
}

class DrumBrake extends Brake {
    public DrumBrake(String name) {
        super(name);
    }

    public String toString() {
        return "(" + name + ", Trommelbremsen)";
    }
}


abstract class Gear { // Oberklasse für alle Schaltungen

    String name; // Name der Schaltung
    public Gear(String name) {
        this.name = name;
    }
    @Override
    public abstract String toString();
}

class DerailleurGear extends Gear {
    public DerailleurGear(String name) {
        super(name);
    }

    public String toString(){
        return "(" + name + ", Kettenschaltung)";
    }

}

class HubGear extends Gear {
    public HubGear(String name) {
        super(name);
    }

    public String toString(){
        return "(" + name + ", Nabenschaltung)";
    }
}



public abstract class Bike { // Oberklasse für alle Fahrräder

    String name; // Name des Fahrrads

    Frame frame;            // Rahmen des Fahrrads
    Brake brake;            // Bremse des Fahrrads
    Gear gear;             // Schaltung des Fahrrads
    public Bike(String name, Frame frame, Brake brake, Gear gear){     // Konstruktoren
        this.frame = frame;
        this.brake = brake;
        this.gear = gear;
        this.name = name;

    }
    public String getName() {
        return name;      // Gibt den Namen zurück
    }

    public void setName(String name) {
        this.name = name; // Setzt oder ändert den Namen
    }

    @Override
    public String toString() {
        return "Name: " + name + "\n" + "Rahmen: " + frame.toString() + "\n" + "Schaltung: " + gear.toString() + "\n" + "Bremse: " + brake.toString();
    }
}


class RacingBike extends Bike { // RacingBike ist eine Unterklasse
    public RacingBike(String name, Frame frame, Brake brake, Gear gear) {
        super(name,frame,brake,gear);
    }
    @Override
    public String toString() {
        return "Rennrad: " + name + "\n" + "Rahmen: " + frame.toString() + "\n" + "Schaltung: " + gear.toString() + "\n" + "Bremse: " + brake.toString();

    }
}

class MountainBike extends Bike {
    public MountainBike(String name, Frame frame, Brake brake, Gear gear)  {
        super(name,frame,brake,gear);
    }
    @Override
    public String toString() {
        return "Mountainbike: " + name + "\n" + "Rahmen: " + frame.toString() + "\n" + "Schaltung: " + gear.toString() + "\n" + "Bremse: " + brake.toString();
    }
}

class EMountainBike extends MountainBike { // E-MountainBike erbt von MountainBike
    public EMountainBike(String name, Frame frame, Brake brake, Gear gear) {
        super(name,frame,brake,gear);
    }
    @Override
    public String toString() {
        return "E-Mountainbike: " + name + "\n" + "Rahmen: " + frame.toString() + "\n" + "Schaltung: " + gear.toString() + "\n" + "Bremse: " + brake.toString();
    }
}

class CityBike extends Bike {
    public CityBike(String name, Frame frame, Brake brake, Gear gear) {
        super(name,frame,brake,gear);
    }
    @Override
    public String toString() {
        return "Stadtfahrad: " + name + "\n" + "Rahmen: " + frame.toString() + "\n" + "Schaltung: " + gear.toString() + "\n" + "Bremse: " + brake.toString();
    }
}

class ECityBike extends CityBike {
    public ECityBike(String name, Frame frame, Brake brake, Gear gear) {
        super(name,frame,brake,gear);
    }
    @Override
    public String toString() {
        return "E-Stadtfahrad: " + name + "\n" + "Rahmen: " + frame.toString() + "\n" + "Schaltung: " + gear.toString() + "\n" + "Bremse: " + brake.toString();
    }
}
