class Player {
    String name;
    int pos = 0;
    int rolls = 0;

    Player(String name) {
        this.name = name;
    }

    boolean rollAndMove() {
        int die = (int) (Math.random() * 6) + 1;
        int opt = (int) (Math.random() * 3);
        rolls++;

        if (opt == 1) {
            if (pos + die <= 100) {
                pos += die;
            }
            System.out.println(name + " rolled " + die + " (Ladder) -> Pos: " + pos);
            return pos < 100;
        } else if (opt == 2) {
            pos -= die;
            if (pos < 0) {
                pos = 0;
            }
            System.out.println(name + " rolled " + die + " (Snake) -> Pos: " + pos);
        } else {
            System.out.println(name + " rolled " + die + " (No Play) -> Pos: " + pos);
        }

        return false;
    }
}

public class SnakeandLadder {
    public static void main(String[] args) {
        Player p1 = new Player("Player 1");
        Player p2 = new Player("Player 2");

        while (p1.pos < 100 && p2.pos < 100) {
            while (p1.rollAndMove()) {
                System.out.println(p1.name + " plays again!");
            }
            if (p1.pos == 100) {
                break;
            }

            while (p2.rollAndMove()) {
                System.out.println(p2.name + " plays again!");
            }
        }

        Player winner = (p1.pos == 100) ? p1 : p2;
        System.out.println("\nWinner: " + winner.name);
        System.out.println("Player 1 rolls: " + p1.rolls);
        System.out.println("Player 2 rolls: " + p2.rolls);
    }
}