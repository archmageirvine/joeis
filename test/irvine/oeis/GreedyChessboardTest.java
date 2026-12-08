package irvine.oeis;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.a269.A269526;
import irvine.oeis.a274.A274640;
import irvine.oeis.a275.A275609;
import irvine.oeis.a308.A308890;
import junit.framework.TestCase;

/**
 * Independently scan earlier points to verify all greedy chessboard exclusions.
 * @author Gregory Morse
 */
public class GreedyChessboardTest extends TestCase {

  private static void point(final List<long[]> prior, final long x, final long y, final int rule, final Z actual) {
    final BitSet prohibited = new BitSet();
    for (final long[] p : prior) {
      final long dx = Math.abs(x - p[0]);
      final long dy = Math.abs(y - p[1]);
      if (rule == 0 ? dx == 0 || dy == 0 || dx == dy
        : rule == 1 ? dx <= 1 && dy <= 1 : dx * dy == 2 && dx + dy == 3) {
        prohibited.set((int) p[2]);
      }
    }
    final int minimum = prohibited.nextClearBit(rule == 1 ? 0 : 1);
    assertEquals(Z.valueOf(minimum), actual);
    prior.add(new long[] {x, y, minimum});
  }

  private static void checkSpiral(final GreedySquareSpiral seq, final int rule) {
    final List<long[]> prior = new ArrayList<>();
    for (long n = 1; n <= 300; ++n) {
      final Z value = seq.next();
      assertEquals(Z.valueOf(n), ZUtils.ulamValue(Z.valueOf(seq.x()), Z.valueOf(seq.y())));
      point(prior, seq.x(), seq.y(), rule, value);
    }
  }

  public void testSpirals() {
    checkSpiral(new A274640(), 0);
    checkSpiral(new A275609(), 1);
    checkSpiral(new A308890(), 2);
  }

  public void testQuadrant() {
    final A269526 seq = new A269526();
    final List<long[]> prior = new ArrayList<>();
    for (int d = 2; d <= 21; ++d) {
      for (int c = 1; c < d; ++c) {
        final Z value = seq.next();
        assertEquals(value, seq.matrixElement(d - c, c));
        point(prior, c, d - c, 0, value);
      }
    }
  }
}
