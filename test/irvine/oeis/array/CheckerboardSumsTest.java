package irvine.oeis.array;

import junit.framework.TestCase;

/**
 * Check both orientations against all binary three-by-four arrays.
 * @author Gregory Morse
 */
public class CheckerboardSumsTest extends TestCase {

  private int count(final boolean diagonal, final boolean middle, final boolean transpose) {
    int count = 0;
    for (int mask = 0; mask < 4096; ++mask) {
      boolean ok = true;
      for (int j = 0; j < 2; ++j) {
        final int d = Integer.bitCount(mask & (1025 << j)) - Integer.bitCount(mask & (260 << j));
        final int m = Integer.bitCount(mask & (80 << j)) - Integer.bitCount(mask & (514 << j));
        ok &= diagonal ? d != 0 : d >= 0;
        ok &= middle ? m != 0 : (transpose ? m <= 0 : m >= 0);
      }
      if (ok) {
        ++count;
      }
    }
    return count;
  }

  public void testCompare() {
    for (final boolean diagonal : new boolean[] {true, false}) {
      for (final boolean middle : new boolean[] {true, false}) {
        final CheckerboardSums seq = new CheckerboardSums(2, diagonal, middle);
        assertEquals(count(diagonal, middle, false), seq.matrixElement(1, 2).intValueExact());
        assertEquals(count(diagonal, middle, true), seq.matrixElement(2, 1).intValueExact());
      }
    }
  }
}
