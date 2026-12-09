package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a144.A144789;
import irvine.oeis.a144.A144790;
import irvine.oeis.a166.A166751;
import irvine.oeis.a277.A277007;
import irvine.oeis.a386.A386705;
import junit.framework.TestCase;

/**
 * Checks binary run conventions and paired-run composition ranks.
 * @author Gregory Morse
 */
public class BinaryRunStatisticsTest extends TestCase {

  private static void check(final Sequence seq, final long... values) {
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testShortest() {
    check(new A144789(), 0, 1, 0, 2, 1, 1, 0);
    check(new A144790(), 1, 1, 2, 1, 1, 2, 3);
  }

  public void testLongRuns() {
    check(new A277007(), 0, 0, 0, 1, 0, 0, 0, 1);
  }

  public void testRanks() {
    final Sequence sequence = new A166751();
    for (int x = 1; x < (1 << 14); ++x) {
      if (Integer.toBinaryString(x).matches("(?:10|1100|111000|11110000|1111100000|111111000000|11111110000000)*")) {
        assertEquals(Z.valueOf(x), sequence.next());
      }
    }
  }

  public void testCompositionSums() {
    final Sequence values = new A166751();
    final Sequence sums = new A386705();
    for (int width = 1; width <= 12; ++width) {
      Z total = Z.ZERO;
      for (int k = 0; k < 1 << (width - 1); ++k) {
        total = total.add(values.next());
      }
      assertEquals(total, sums.next());
    }
  }
}
