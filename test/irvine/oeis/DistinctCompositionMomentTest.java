package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests sorted-part moments against direct enumeration of compositions.
 * @author Gregory Morse
 */
public class DistinctCompositionMomentTest extends TestCase {

  private static void literal(final int rest, final int used, final int minimum, final int maximum,
                              final int recordMinima, final int recordMaxima, final long[] totals) {
    if (rest == 0) {
      totals[0] += used == 0 ? 0 : minimum;
      totals[1] += maximum;
      totals[2] += recordMinima;
      totals[3] += recordMaxima;
      return;
    }
    for (int p = 1; p <= rest; ++p) {
      if ((used & (1 << p)) == 0) {
        literal(rest - p, used | (1 << p), Math.min(p, minimum), Math.max(p, maximum),
            recordMinima + (p < minimum ? p : 0), recordMaxima + (p > maximum ? p : 0), totals);
      }
    }
  }

  public void testMoments() {
    final DistinctCompositionMomentSequence.Statistic[] stats = DistinctCompositionMomentSequence.Statistic.values();
    final Sequence[] sequences = new Sequence[stats.length];
    for (int j = 0; j < stats.length; ++j) {
      sequences[j] = new DistinctCompositionMomentSequence(stats[j]);
    }
    for (int n = 0; n <= 14; ++n) {
      final long[] totals = new long[stats.length];
      literal(n, 0, Integer.MAX_VALUE, 0, 0, 0, totals);
      for (int j = 0; j < stats.length; ++j) {
        assertEquals(Z.valueOf(totals[j]), sequences[j].next());
      }
    }
  }
}
