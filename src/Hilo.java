public class Hilo extends Thread{

    private int id;

    public Hilo(int id) {
        this.id = id;
    }
    public void run() {

        for (int i = 1; i <= 8; i++) {
            System.out.println("Soy el Hilo: " + id + " - iteración: " + (i));
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
