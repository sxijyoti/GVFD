package OOP;

interface MusicApp {
    boolean play(String song);
}

class Spotify implements MusicApp {
    public boolean play(String song) {
        System.out.println("Playing on Spotify: " + song);
        return true;
    }
}

class YoutubeMusic implements MusicApp {
    public boolean play(String song) {
        System.out.println("Playing on YoutubeMusic: " + song);
        return true;
    }
}

class AmazonMusic implements MusicApp {
    public boolean play(String song) {
        System.out.println("Playing on AmazonMusic: " + song);
        return true;
    }
}

class Phone {
    void listen(String song, MusicApp app) {
        if (song.isEmpty()) {
            System.out.println("No song selected. Playback failed.");
        } else {
            app.play(song);
            System.out.println("Enjoy the music!\n");
        }
    }
}

public class MusicDemo {
    public static void main(String[] args) {
        Phone p = new Phone();

        p.listen("Shape of You", new Spotify());
        p.listen("Blinding Lights", new AmazonMusic());
        p.listen("About Yout", new YoutubeMusic());
    }
}