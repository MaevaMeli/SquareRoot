package squareroot;

/**
 * Realisierung einer Methode , die true liefert ,wenn der erste Parameter die Quadrawurzel der
 * zweite ist.
 */
public class SquareRoot {
  /**
   * Diese metheode verwendet Variable der typ int, long und boolean .
   *
   * @param quadrawurzel erste Parameter
   * @param realzahl     zweite Parameter
   * @return true , wenn der erste Parameter die Quadrawurzel der zweite ist
   */
  public static boolean isSquareRoot(int quadrawurzel, long realzahl) {

    return ((long) quadrawurzel * quadrawurzel == realzahl) && quadrawurzel >= 0;
    /*
     * Die zwei Bedingungen auf der linke und rechte Seite der boolean Operator && müssen erfüllt
     * bzw true sein ,damit  der Programm true liefert .
     * wenn eine der Bedigungen nicht erfüllt ist bzw false ist, wird das programm False liefert .
     */

  }

  /**
   * Prints values of the call methode to the screen and run the program.
   *
   * @param args not used
   */
  public static void main(String[] args) {

    /*isSquareRoot(-5, 25); //false weil der erste parameter ist < 0.
    isSquareRoot(6, 36);  // true weil der erste parameter positif ist.
    isSquareRoot(1_000_000_000, 1_000_000_000_000_000_000L);//true
    isSquareRoot(46341, -2147479014);//false*/
    System.out.println(isSquareRoot(-5, 25));
    System.out.println(isSquareRoot(6, 36));
    System.out.println(isSquareRoot(1_000_000_000, 1_000_000_000_000_000_000L));
    System.out.println(isSquareRoot(46341, -2147479014));

  }


}