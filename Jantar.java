public class Jantar {
    public static void main(String[] args) {
        int quantidadeFilosofos = 5;
        Filosofo[] filosofos = new Filosofo[quantidadeFilosofos];
        Garfo[] garfos = new Garfo[quantidadeFilosofos];

        for (int i = 0; i < quantidadeFilosofos; i++) {
            garfos[i] = new Garfo(i);
        }

        for (int i = 0; i < quantidadeFilosofos; i++) {
            Garfo garfoEsq = garfos[i];
            Garfo garfoDir = garfos[(i + 1) % quantidadeFilosofos];

            filosofos[i] = new Filosofo(i, garfoEsq, garfoDir);

            filosofos[i].start();
        }
    }
}