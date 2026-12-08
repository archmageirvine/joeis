package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests exact weighted margin counts by enumerating the array entries.
 * @author Gregory Morse
 */
public class OrderedWeightedMarginsTest extends TestCase {

  private static long literal(final int r, final int c, final int bound, final Z[] rowWeight, final Z[] colWeight,
                              final Z[] totals, final Z previous, final Z rowSum) {
    if (r == rowWeight.length) {
      for (int j = 1; j < totals.length; ++j) {
        if (totals[j - 1].compareTo(totals[j]) > 0) {
          return 0;
        }
      }
      return 1;
    }
    final Z old = totals[c];
    long count = 0;
    for (int x = 0; x <= bound; ++x) {
      final Z value = rowSum.add(colWeight[c].multiply(x));
      totals[c] = old.add(rowWeight[r].multiply(x));
      if (c + 1 == totals.length) {
        if (value.compareTo(previous) >= 0) {
          count += literal(r + 1, 0, bound, rowWeight, colWeight, totals, value, Z.ZERO);
        }
      } else {
        count += literal(r, c + 1, bound, rowWeight, colWeight, totals, previous, value);
      }
    }
    totals[c] = old;
    return count;
  }

  private static Z[] weights(final int length, final int power) {
    final Z[] weights = new Z[length];
    for (int j = 0; j < length; ++j) {
      weights[j] = Z.valueOf(j + 1).pow(power);
    }
    return weights;
  }

  private static Z literal(final int n, final int k, final int bound, final int a, final int b) {
    final Z[] totals = new Z[k];
    Arrays.fill(totals, Z.ZERO);
    return Z.valueOf(literal(0, 0, bound, weights(n, b), weights(k, a), totals, Z.ZERO, Z.ZERO));
  }

  public void testLiteralArrays() {
    for (int k = 1; k <= 3; ++k) {
      for (int a = 0; a <= 2; ++a) {
        for (final int b : new int[] {0, 1, 3, 80}) {
          final OrderedWeightedMargins rows = new OrderedWeightedMargins(k, 2, a, b);
          for (int n = 1; n <= 3; ++n) {
            assertEquals(literal(n, k, 2, a, b), rows.term(n - 1));
          }
          assertEquals(literal(2, k, 2, a, b), rows.term(1));
        }
      }
    }
  }

  public void testHighWeightsWithTiedScores() {
    for (final int a : new int[] {0, 1, 4}) {
      final OrderedWeightedMargins rows = new OrderedWeightedMargins(2, 2, a, 4);
      for (int n = 1; n <= 5; ++n) {
        assertEquals(literal(n, 2, 2, a, 4), rows.term(n - 1));
      }
    }
  }
}
