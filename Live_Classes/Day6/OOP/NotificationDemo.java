package OOP;
class Notificaton{
    protected String r;
    Notificaton(String r){
        this.r=r;
    }
    void send(String m){
        System.out.println("Sending notification to: "+r);
    }
}
class EmailNotification extends Notificaton{
    EmailNotification(String r){
        super(r);
    }
    @Override
    void send(String m){
        System.out.println("Sending email to: "+r+" Subject: "+m);
    }
}
class WhtpNotification extends Notificaton{
    WhtpNotification(String r){
        super(r);
    }
    @Override
    void send(String m){
        System.out.println("Sending Whatsapp to: "+r+" Subject: "+m);
    }
}
class SMSNotification extends Notificaton{
    SMSNotification(String r){
        super(r);
    }
    @Override
    void send(String m){
        System.out.println("Sending SMS to: "+r+" Subject: "+m);
    }
}

public class NotificationDemo {
    public static void main(String[] args) {
        Notificaton[] channels = {new EmailNotification("aisha@gmail.com"),
                new WhtpNotification("Hi!... "),
                new SMSNotification(("+91 999999999"))};

        for (Notificaton n : channels) {
            n.send("Your order is out for delivery");
        }
    }
}