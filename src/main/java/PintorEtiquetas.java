/**
 * Dibujos de texto para etiquetas y para el almacén.
 * Los métodos no escriben en pantalla: devuelven el dibujo como un String
 * en el que cada línea termina con un salto de línea ("\n").
 *
 * @author
 */
public class PintorEtiquetas {

    /**
     * Dibuja una caja con el ancho y el alto interiores indicados.
     * Ejemplo con ancho 4 y alto 2:
     * <pre>
     * +----+
     * |    |
     * |    |
     * +----+
     * </pre>
     */
    public String dibujarCaja(int ancho, int alto) {
      String tapa = "+" + repetir('-', ancho) + "+\n";
      String lado ="|" + repetir(' ', ancho) + "|\n";

      String caja = tapa;
      for (int i = 1; i <= alto; i++){
          caja += lado;
      }
      caja += tapa;
      return caja;
    }

    /**
     * Dibuja una pila de paquetes con forma de pirámide: el nivel de arriba
     * tiene un paquete y cada nivel tiene uno más que el anterior. Cada
     * paquete es "[#]" y cada nivel se desplaza 2 espacios a la derecha
     * respecto al de debajo. Ejemplo con 3 niveles:
     * <pre>
     *     [#]
     *   [#][#]
     * [#][#][#]
     * </pre>
     */
    public String dibujarPila(int niveles) {
        String pila = "";

        for (int i = 1; i <= niveles; i++) {

            pila+= repetir(' ',(niveles - i) * 2);

            for (int j = 1; j <= i; j++) {
                pila += "[#]";
            }
            pila += "\n";
        }
        return pila;
    }

    /**
     * Dibuja un código de barras sencillo. Cada cifra del código, de izquierda
     * a derecha, se representa con tantas barras '|' como valga la cifra más
     * una. Las cifras se separan con un espacio, y no hay espacio al final de
     * la línea. Esa línea se repite en tantas filas como indique la altura, y
     * debajo se escribe el código.
     * Ejemplo con el código 102 y altura 2:
     * <pre>
     * || | |||
     * || | |||
     * 102
     * </pre>
     */
    public String dibujarCodigoBarras(int codigo, int altura) {
        int divisor = 1;
        while (codigo / divisor >= 10){
            divisor *= 10;
        }

        String linea = "";

        while (divisor > 0){
            int cifra = (codigo /divisor ) % 10 ;
            linea += repetir('|', cifra + 1);

            if (divisor > 1){
                linea += " ";
            }
            divisor /= 10;
        }
        String barras = "";
        for (int i =1; i <= altura; i++){
            barras += linea + "\n";
        }
        barras += codigo + "\n";
        return barras;
    }

    /**
     * Dibuja una tabla con el precio de enviar de 1 a maxKilos kilos, con las
     * columnas alineadas a la derecha y los precios con dos decimales.
     * Ejemplo con maxKilos 3:
     * <pre>
     * Kilos |    Precio
     * ------+----------
     *     1 |    3,70 €
     *     2 |    4,90 €
     *     3 |    6,10 €
     * </pre>
     * La primera columna mide 5 caracteres y la segunda 9. Los números usan
     * el formato decimal del sistema (coma en un sistema en español).
     */
    public String dibujarTablaPrecios(CalculadoraEnvios calculadora, int maxKilos) {
        // TODO
        return "";
    }

    /**
     * @return un String con el carácter repetido las veces indicadas
     * ("" si veces es 0)
     */
    private String repetir(char caracter, int veces) {
        String texto = "";
        for (int i = 1; i <= veces; i++){
            texto += caracter;
        }
        return texto;
    }
}
