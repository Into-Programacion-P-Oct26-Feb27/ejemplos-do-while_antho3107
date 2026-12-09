/*
Que se genere una solución que permita presenta lo siguiente, con una sola cadena
acumuladora

1
2
3
4
5
6
7
8
9
10

Y presente la suma
 */
package ejemplos02;

/**
 *
 * @author reroes
 */
public class Ejemplo01 {

    public static void main(String[] args) {
        String informe = "";
        int contador = 1;
        int suma = 0;
        do {
            //informe = String.format("%s\n%d", informe, contador);
            //informe = String.format("\n%d", contador);
            
            suma = suma + contador;
            
            contador = contador + 1;
            
        } while (contador <= 10);
        
        informe = String.format("%s\nLa suma es: %d\n", informe, suma);
        
        System.out.printf("%s\n", informe);
    }

}
/*
1) informe: presenta lo que ya tenia guardado previamente "informe" y agrega
nuevo valores que en este caso seria los valores de contador y por cada vuelta
agrega un nuevo valor a informe

2) informe: el valor de informe esta siendo reemplazado por lo que vale
contador en cada vuelta por eso el ultimo valor de informe es 10 porque es la
ultima vuelta que da el ciclo.
*/
