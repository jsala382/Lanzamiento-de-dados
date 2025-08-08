package dado;

import java.util.Random;

public class Dado {
    private Random random;

    public Dado() {
        random = new Random();
    }

    public int lanzarDado() {
        int dadoLanzado = random.nextInt(6) + 1;
        return dadoLanzado;
    }
}
