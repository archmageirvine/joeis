package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent coordinate enumeration for the A5 overlattices.
 * @author Gregory Morse
 */
public class A5GlueThetaSeriesTest extends TestCase {

  private void count(final int depth, final int index, final int scale, final int r, final int norm,
                     final int remaining, final int total, final long[] bins) {
    if (depth == 5) {
      final int x = -total;
      final int full = norm - remaining + x * x;
      if (Math.floorMod(x, index) == r && full <= norm) {
        final int numerator = full * scale;
        final int denominator = 2 * index * index;
        assertEquals(0, numerator % denominator);
        ++bins[numerator / denominator];
      }
    } else {
      final int bound = (int) Math.sqrt(remaining);
      for (int x = -bound + Math.floorMod(r + bound, index); x <= bound; x += index) {
        count(depth + 1, index, scale, r, norm, remaining - x * x, total + x, bins);
      }
    }
  }

  private void check(final int index, final int scale) {
    final long[] bins = new long[33];
    final int norm = (bins.length - 1) * 2 * index * index / scale;
    for (int r = 0; r < index; ++r) {
      count(0, index, scale, r, norm, norm, 0, bins);
    }
    final Sequence sequence = new A5GlueThetaSeries(index, scale);
    for (final long bin : bins) {
      assertEquals(Z.valueOf(bin), sequence.next());
    }
  }

  public void testIndexTwo() {
    check(2, 4);
  }

  public void testIndexThree() {
    check(3, 3);
  }
}
