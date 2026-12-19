import java.util.Scanner;

public class FlipCoin{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter how many times to flip:");
        int ip = input.nextInt();

        if (ip <= 0){
            System.out.println("Please enter positive number!");
            input.close();
            return;
        }

        int h = 0;
        int t = 0;

        for (int i=0; i< ip; i++){
            if (Math.random() < 0.5){
                t++;
            } else {
                h++;
            }
        }

        double hperc = (h*100.0)/ip;
        double tperc = (t*100.0)/ip;

        System.out.printf("Heads: %.2f%% %n", hperc);
        System.out.printf("Tails: %.2f%% %n", tperc);

    }

}