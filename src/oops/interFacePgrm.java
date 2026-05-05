package oops;

interface TvRemote {
    void channelUp();
    void channeldown();
}
interface smartTVRemote extends TvRemote 
{
    void Netflix();
}
class Tv implements smartTVRemote
{

    public void channelUp() {
        System.out.println("Channel Up");
    }

    public void channeldown() {
        System.out.println("Channel Down");
    }

    public void Netflix() {
        System.out.println("Opening Netflix");
    }

    // 🔹 Overloading inside same class
    void volume(int level) {
        System.out.println("Volume: " + level);
    }

    void volume(int level, String mode) {
        System.out.println("Volume: " + level + " Mode: " + mode);
    }
}
public class interFacePgrm
{
    public static void main(String[] args) {

        Tv t = new Tv();

        t.channelUp();
        t.channeldown();
        t.Netflix();

        // Overloading calls
        t.volume(10);
        t.volume(15, "Night Mode");
    }
}