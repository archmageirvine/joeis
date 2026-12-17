package irvine.oeis.array;

import junit.framework.TestCase;

/**
 * Exhaustive check of two adjacent windows.
 * @author Gregory Morse
 */
public class SpacedDiagonalSumsTest extends TestCase {

  public void testCompare() {
    for (final boolean unequal : new boolean[] {true, false}) {
      int count = 0;
      for (int mask = 0; mask < 4096; ++mask) {
        boolean ok = true;
        for (int j = 0; j < 2; ++j) {
          final int a = Integer.bitCount(mask & (1025 << j));
          final int b = Integer.bitCount(mask & (260 << j));
          ok &= unequal ? a != b : a >= b;
        }
        if (ok) {
          ++count;
        }
      }
      assertEquals(count, new SpacedDiagonalSums(2, unequal).matrixElement(1, 2).intValueExact());
    }
  }
}
