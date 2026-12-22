package OOP;

class Avenger{
    void saveEarth(){
        System.out.println("Saving Earth..");

    }
    void helpPeople(){
        System.out.println("Helping People..");
    }
}
class SpiderMan extends Avenger{
    String l="New York";
    String p="Webbing";
    void usePower() {
        System.out.println("Spiderman uses " + p);
    }
    void sd(){
        System.out.println("Spiderman Details...");
        System.out.println("Spiderman Location: "+l);
        System.out.println("Spiderman power: "+p);
    }
}
public class AvengerAssemble {
    public static void main(String[] args) {
        SpiderMan sp= new SpiderMan();
        sp.saveEarth();
        sp.helpPeople();
        sp.usePower();
        sp.sd();
    }
}

