package Matematicas;

public class mates {

    public static boolean esCapicua(long numero) {
        if (numero == voltea(numero)) {
            return true;
        } else
            return false;
    }

    public static long contadorDigitos(long numeroAContar){
        int digitos = 0;
        while (numeroAContar > 0){
            numeroAContar/=10;
            digitos++;
        }
        return digitos;
    }

    public static int sacarNumeroEnUnaPosicion(Long numeroASacarPosicion, int posicionDelNumeroASacar) {
        Long aux = voltea(numeroASacarPosicion);
        int contador = 0;
        int numeroQueQueremosSacar = 0;
        while (aux > 0){
            if (posicionDelNumeroASacar == contador){
                numeroQueQueremosSacar = (int)(aux % 10);
            }
            aux/=10;
            contador++;
        }
        return numeroQueQueremosSacar;
    }

    public static Long quitarNumerosPorDetras(Long numeroAQuitarPorAtras, int posicionDelNumeroAQuitar){
        Long aux = volteaSinQuitarUno(numeroAQuitarPorAtras);
        int contador = 0;
        Long numeroFinal = 0L;
        while (aux > 0){
            if (contador >= posicionDelNumeroAQuitar){
                numeroFinal = (numeroFinal * 10) + (aux % 10);
            }
            aux/=10;
            contador++;
        }
        return numeroFinal/10;
    }

    public static long volteaSinQuitarUno(long numero){
        long aux = (numero * 10) + 1;
        long volteado = 0;
        while (aux > 0) {
            volteado = (volteado * 10) + (aux % 10);
            aux /= 10;
        }
        return volteado;
    }

    public static long voltea(long numero) {
        long aux = (numero * 10) + 1;
        long volteado = 0;
        long contador = 0;
        while (aux > 0) {
            volteado = (volteado * 10) + (aux % 10);
            aux /= 10;
            contador++;
        }
        return quitarUnos(volteado, contador);
    }

    public static long quitarUnos(long volteado, long contador){
        long volteadoSinUnos = volteado % (long) Math.pow(10, contador - 1);
        return volteadoSinUnos;
    }

    public static boolean esPrimo(long numeroQuePuedeSerPrimo) {
        for (int i = 2; i < numeroQuePuedeSerPrimo; i++) {
            if ((numeroQuePuedeSerPrimo % i) == 0)
                return false;
        }
        return true;
    }
    public static long siguientePrimo(long siguientePrimo){
        boolean primo = false;
        while (!primo){
            siguientePrimo++;
            if (esPrimo(siguientePrimo))
                primo = true;
        }
        return siguientePrimo;
    }

    public static double potencia(double base, double potencia){
        double aux = base;
        for (int i = 1; i < potencia; i++){
            aux *= base;
        }
        return aux;
    }



}
