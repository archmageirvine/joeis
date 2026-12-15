package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import junit.framework.TestCase;

/**
 * Test single pair sums against direct enumeration on small rectangles.
 * @author Gregory Morse
 */
public class SinglePairSumStripTest extends TestCase {

  private long brute(final int w, final int h, final int colors, final int target, final Directions dir, final boolean exact) {
    final int[] digits = new int[w * h];
    long count = 0;
    for (int t = Z.valueOf(colors).pow(digits.length).intValueExact() - 1; t >= 0; --t) {
      int v = t;
      int pairs = 0;
      for (int i = 0; i < digits.length; ++i) {
        digits[i] = v % colors;
        v /= colors;
        for (int j = 0; j < i; ++j) {
          final int dy = i / w - j / w;
          final int dx = i % w - j % w;
          if (dy <= 1 && Math.abs(dx) <= 1 && dir.includes(dy, dx) && digits[i] + digits[j] == target) {
            ++pairs;
          }
        }
      }
      if (pairs == 1 || (!exact && pairs == 0)) {
        ++count;
      }
    }
    return count;
  }

  public void testSmall() {
    for (final Directions dir : Directions.values()) {
      for (final boolean exact : new boolean[] {false, true}) {
        for (int colors = 2; colors <= 5; ++colors) {
          final int target = Math.max(2, colors - 1);
          for (int w = 1; w <= 3; ++w) {
            final Sequence seq = new SinglePairSumStrip(w, colors, target, dir, exact);
            for (int h = 1; w * h <= 6; ++h) {
              assertEquals(Z.valueOf(brute(w, h, colors, target, dir, exact)), seq.next());
            }
          }
        }
      }
    }
  }
}
