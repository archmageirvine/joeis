package irvine.oeis.triangle;

import irvine.math.MemoryFunctionInt2;
import irvine.math.z.Z;
import irvine.oeis.a185.A185646;
import irvine.oeis.a239.A239331;
import junit.framework.TestCase;

/**
 * Tests for continued-fraction and rational column arrays.
 * @author Gregory Morse
 */
public class SeriesColumnArrayTest extends TestCase {

  public void testContinuedFraction() {
    final A185646 seq = new A185646();
    for (int k = 0; k < 6; ++k) {
      final int column = k;
      final MemoryFunctionInt2<Z> oracle = new MemoryFunctionInt2<>() {
        @Override
        protected Z compute(final int n, final int d) {
          if (n == 0) {
            return Z.ONE;
          }
          Z sum = Z.ZERO;
          for (int j = 0; j <= n - d; ++j) {
            sum = sum.add(get(j, d + 1).multiply(get(n - d - j, d)));
          }
          for (int j = 0; j <= n - 2 * d - column; ++j) {
            sum = sum.subtract(get(j, d + 1).multiply(get(n - 2 * d - column - j, d)));
          }
          return sum;
        }
      };
      for (int n = 0; n < 20; ++n) {
        assertEquals(oracle.get(n, 1), seq.matrixElement(n, k));
      }
    }
  }

  public void testRationalColumns() {
    final A239331 seq = new A239331();
    assertEquals(Z.ONE, seq.matrixElement(3, 0));
    assertEquals(Z.valueOf(22), seq.matrixElement(2, 3));
  }
}
