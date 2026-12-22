package OOP;

 class Lockerapp {
    private int m = 60000;
    public void dpst(int amt){
        if(amt > 0){
            m = m + amt;
        }
    }
    public void wd(int amt){
        if(amt > 0 && amt <= m){
            m = m - amt;
        } else{
            System.out.println(("Invalid Withdrawal"));
        }
    }
    public int Cb(){
        return m;
    }
}

    public class Locker {
        public static void main(String[] args) {
            Lockerapp l = new Lockerapp();
            System.out.println(("Balance before deposit: " + l.Cb()));
            l.dpst(10000);
            System.out.println(("Balance after deposit: " + l.Cb()));
            l.wd(5000);
            System.out.println(("Final balance after withdrawing: " + l.Cb()));
        }

    }