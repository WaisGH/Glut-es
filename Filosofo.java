import java.util.concurrent.ThreadLocalRandom;

public class Filosofo extends Thread {
    private final int id;
    private final Garfo garfoEsquerdo;
    private final Garfo garfoDireito;

    public Filosofo(int id, Garfo garfoEsquerdo, Garfo garfoDireito) {
        this.id = id;
        this.garfoEsquerdo = garfoEsquerdo;
        this.garfoDireito = garfoDireito;
    }

    private void pensar() throws InterruptedException {
        System.out.println("Filósofo " + id + " está pensando...");
        Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3000));
    }

    private void comer() throws InterruptedException {
        System.out.println("Filósofo " + id + " está COMENDO.");
        Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3000));
    }

    @Override
    public void run() {
        try {
            while (true) {
                pensar();

                Garfo primeiroGarfo = (garfoEsquerdo.getId() < garfoDireito.getId()) ? garfoEsquerdo : garfoDireito;
                Garfo segundoGarfo = (garfoEsquerdo.getId() < garfoDireito.getId()) ? garfoDireito : garfoEsquerdo;

                synchronized (primeiroGarfo) {
                    System.out.println("Filósofo " + id + " pegou o primeiro garfo (" + primeiroGarfo.getId() + ")");

                    synchronized (segundoGarfo) {
                        System.out.println("Filósofo " + id + " pegou o segundo garfo (" + segundoGarfo.getId() + ") e vai comer.");

                        comer();

                        System.out.println("Filósofo " + id + " terminou de comer e soltou os garfos.");
                    }

                }

            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
    }
}