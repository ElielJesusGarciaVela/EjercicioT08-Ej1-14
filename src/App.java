import Matematicas.mates;

public class App {
        public static void main(String[] args) throws Exception {

                // // Número Capicúa

                // Long numeroCapicua = Long
                //                 .parseLong(System.console().readLine("Introduzca un número que crea que es capícua: "));
                // System.out.print("El " + numeroCapicua);
                // System.out.println((mates.esCapicua(numeroCapicua)) ? " es capicúa" : " no es capicúa");

                // // Número primo

                // Long numeroPrimo = Long
                //                 .parseLong(System.console().readLine("Introduzca un número que crea que es primo: "));
                // System.out.print("El " + numeroPrimo);
                // System.out.println(mates.esPrimo(numeroPrimo) ? " es primo" : " no es primo");

                // // Siguiente número primo al introducido

                // if (mates.esPrimo(numeroPrimo))
                //         System.out.println(
                //                         "El número primo siguiente a " + numeroPrimo + " es "
                //                                         + (mates.siguientePrimo(numeroPrimo)));

                // // Potencia

                // Long potencia = Long.parseLong(System.console().readLine("Dame una potencia: "));
                // int base = Integer.parseInt(System.console().readLine("Dame una base: "));
                // System.out.println(base + "^" + potencia + " = " + (mates.potencia(base, potencia)));

                // // Contador de dígitos

                // Long numeroAContar = Long
                //                 .parseLong(System.console()
                //                                 .readLine("Dame un número y te digo cuantos dígitos tiene: "));
                // System.out.println(mates.contadorDigitos(numeroAContar));

                // // Volteado

                // Long numeroAVoltear = Long
                //                 .parseLong(System.console().readLine("Introduce un número y le daré la vuelta: "));
                // System.out.println("El número " + numeroAVoltear + " al darle la vuelta es "
                //                 + (mates.voltea(numeroAVoltear)));

                // // Posicion dígito

                // Long numeroASacarPosicion = Long.parseLong(System.console().readLine("Introduce un número entero: "));
                // int posicionDelNumeroASacar = Integer.parseInt(System.console().readLine(
                //                 "Introduce la posición del número que quieres sacar (comenzando en 0): "));
                // System.out.println("En la posición " + posicionDelNumeroASacar + " esta el número "
                //                 + mates.sacarNumeroEnUnaPosicion(numeroASacarPosicion, posicionDelNumeroASacar));

                // Quitar números por atras

                Long numeroAQuitarPorAtras = Long.parseLong(System.console().readLine("Introduce un número entero: "));
                int posicionDelNumeroAQuitar = Integer.parseInt(System.console().readLine(
                                "Introduce la posición en la que quieres empezar a quitar números (comenzando en 0): "));
                System.out.println(
                                "Al " + numeroAQuitarPorAtras + " se le ha quitado " + posicionDelNumeroAQuitar
                                                + " y ahora es " + (mates.quitarNumerosPorDetras(numeroAQuitarPorAtras,
                                                                posicionDelNumeroAQuitar)));
        }
}
