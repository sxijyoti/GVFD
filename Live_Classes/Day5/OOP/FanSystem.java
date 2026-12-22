
package OOP;

class Appliance {
    void switchOn() {
        System.out.println("Appliance is switched ON..");
    }

    void switchOff() {
        System.out.println("Appliance is switched OFF..");
    }
}

class Fan extends Appliance {
    String b = "Atomberg";
    String s = "5 Speed";
    int p=28;

    void rotate() {
        System.out.println("Fan is rotating..");
    }

    void details() {
        System.out.println("Fan Details...");
        System.out.println("Brand: " + b);
        System.out.println("Speed: " + s);
        System.out.println("Power(W): "+p+" W");
    }
}
class Mixer extends Appliance {
    String b = "Bosch";
    int p=75;

    void details() {
        System.out.println("Mixer Details...");
        System.out.println("Brand: " + b);
        System.out.println("Power(W): "+p + " W");
    }
}

public class FanSystem {
    public static void main(String[] args) {
        Fan f = new Fan();
        Mixer m = new Mixer();
        f.switchOn();
        f.switchOff();
        f.rotate();
        f.details();
        m.switchOn();
        m.switchOff();
        m.details();
    }
}
