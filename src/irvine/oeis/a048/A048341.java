package irvine.oeis.a048;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A048341 Equal to the sum of its digits raised to its reversed digits power (0^0=1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A048341 extends FiniteSequence {

  private static final int[][] POWERS = new int[10][10];

  static {
    for (int d = 0; d < 10; ++d) {
      POWERS[d][0] = 1;
      for (int k = 1; k < 10; ++k) {
        POWERS[d][k] = d * POWERS[d][k - 1];
      }
    }
  }

  // Opposite digits contribute a^b + b^a. Only the multiset of
  // unordered pairs matters when generating candidate sums.
  private static void search(final TreeSet<Z> values, final int[] digits, final long lo, final int pairs, final int min, final long sum) {
    if (pairs > 0) {
      for (int a = min / 10; a < 10; ++a) {
        for (int b = Math.max(a, min - 10 * a); b < 10; ++b) {
          search(values, digits, lo, pairs - 1, 10 * a + b, sum + POWERS[a][b] + POWERS[b][a]);
        }
      }
    } else if (sum >= lo && sum < 10 * lo) {
      long t = sum;
      for (int i = 0; i < digits.length; ++i) {
        digits[i] = (int) (t % 10);
        t /= 10;
      }
      long check = 0;
      for (int i = 0; i < digits.length; ++i) {
        check += POWERS[digits[i]][digits[digits.length - i - 1]];
      }
      if (sum == check) {
        values.add(Z.valueOf(sum));
      }
    }
  }

  /** Construct the sequence. */
  public A048341() {
    super(0, FINITE, new Z[0]);
    // With k digits, n <= k * 9^9, impossible for k >= 11.
    final TreeSet<Z> values = new TreeSet<>();
    long lo = 1;
    for (int k = 1; k <= 10; ++k) {
      final int[] digits = new int[k];
      if ((k & 1) == 0) {
        search(values, digits, lo, k / 2, 0, 0);
      } else {
        for (int d = 0; d < 10; ++d) {
          search(values, digits, lo, k / 2, 0, POWERS[d][d]);
        }
      }
      lo *= 10;
    }
    for (final Z n : values) {
      add(n);
    }
  }
}
