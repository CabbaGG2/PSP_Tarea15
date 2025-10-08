//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        Hilo hilo3 = new Hilo(3);
        hilo3.start();
        hilo3.join();
        Hilo hilo2 = new Hilo(2);
        hilo2.start();
        hilo2.join();
        Hilo hilo = new Hilo(1);
        hilo.start();
        hilo.join();
        System.out.println("-Programa principal finalizado-");

    }
}