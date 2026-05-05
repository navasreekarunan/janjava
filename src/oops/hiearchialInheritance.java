package oops;

class phone {
    public void call() {
        System.out.println("call method");
    }
}

class samsung extends phone {
    public void samsungmthd() {
        System.out.println("samsung method");
    }
}

class Iphone extends phone {
    public void iphonemthd() {
        System.out.println("iphone method");
    }
}

public class hiearchialInheritance {
    public static void main(String[] args) {

        samsung s = new samsung();
        s.call();
        s.samsungmthd();

        Iphone i = new Iphone();
        i.call();
        i.iphonemthd();
    }
}