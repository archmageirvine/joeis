package irvine.oeis;

import java.util.function.IntPredicate;

import irvine.math.z.Z;
import irvine.oeis.base.LastDigitProductCountSequence;
import irvine.oeis.base.LastDigitProductSequence;
import junit.framework.TestCase;

/**
 * Check last-digit product counters and enumerators against explicit factorizations.
 * @author Gregory Morse
 */
public class LastDigitProductFamiliesTest extends TestCase {

  private static final int LIMIT = 100000;

  private static boolean[][] explicitProducts() {
    final boolean[][] present = new boolean[10][LIMIT];
    for (final int digit : new int[] {1, 3, 4, 6, 7, 8}) {
      for (int a = digit == 1 ? 11 : digit; a * a < LIMIT; a += 10) {
        for (int b = a; a * b < LIMIT; b += 10) {
          present[digit][a * b] = true;
        }
      }
    }
    return present;
  }

  private static void testCounts(final Sequence seq, final IntPredicate belongs) {
    for (int hi = 10; hi <= LIMIT; hi *= 10) {
      long count = 0;
      for (int n = hi / 10; n < hi; ++n) {
        if (belongs.test(n)) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), seq.next());
    }
  }

  public void testCounts() {
    final boolean[][] present = explicitProducts();
    for (final int d : new int[] {1, 3, 4, 6, 7, 8}) {
      testCounts(new LastDigitProductCountSequence(d), n -> present[d][n]);
    }
    testCounts(new LastDigitProductCountSequence(3, 7, false), n -> present[3][n] || present[7][n]);
    testCounts(new LastDigitProductCountSequence(3, 7, true), n -> present[3][n] && present[7][n]);
    testCounts(new LastDigitProductCountSequence(4, 6, false), n -> present[4][n] || present[6][n]);
    testCounts(new LastDigitProductCountSequence(4, 6, true), n -> present[4][n] && present[6][n]);
  }

  public void testLists() {
    final boolean[][] present = explicitProducts();
    final Sequence seq = new LastDigitProductSequence(16, 20, true, 4, 6);
    for (int n = 1; n < 1000; ++n) {
      if (present[4][n] && present[6][n]) {
        assertEquals(Z.valueOf(n), seq.next());
      }
    }
  }
}
