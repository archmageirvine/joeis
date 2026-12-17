package irvine.oeis.array;

import junit.framework.TestCase;

/**
 * Compares the deadline calculation with the general strip counter.
 * @author Gregory Morse
 */
public class CityBlockRectanglesTest extends TestCase {

  public void testRectangles() {
    for (int min = 0; min <= 1; ++min) {
      final CityBlockMatches a = new CityBlockMatches(min, 3 + min);
      final CityBlockMatches b = new CityBlockRectangles(min, 3 + min);
      for (int i = 1; i <= 3; ++i) {
        for (int j = 1; j <= 4; ++j) {
          assertEquals(a.matrixElement(i, j), b.matrixElement(i, j));
        }
      }
    }
  }
}
