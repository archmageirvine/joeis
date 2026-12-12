package irvine.oeis.a240;

import irvine.math.z.Z;
import irvine.oeis.a286.A286003;
import irvine.oeis.a286.A286004;
import irvine.oeis.a286.A286005;
import irvine.oeis.a286.A286006;
import junit.framework.TestCase;

/**
 * Tests the factorial exponent filters against the inverse valuation.
 * @author Gregory Morse
 */
public class FactorialExponentPositionsTest extends TestCase {

  public void testFilters() {
    final A240751 first = new A240751();
    final FactorialExponentPositions[] filters = {new A286003(), new A286004(), new A286005(), new A286006()};
    final int[] primes = {3, 5, 7, 11};
    for (int n = 1; n <= 2000; ++n) {
      first.next();
      for (int k = 0; k < filters.length; ++k) {
        if (first.exponentPrime().equals(Z.valueOf(primes[k]))) {
          assertEquals(Z.valueOf(n), filters[k].next());
        }
      }
    }
  }
}
