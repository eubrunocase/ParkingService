public class main {
    public static void main(String[] args) {
        try {
            hello();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void hello() throws InterruptedException {
        Thread.ofVirtual().start(() -> System.out.println("Hello World!")).join();
    }
}
