package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A401470 a(n) is the number of n-digit numbers with distinct digits that are divisible by n.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A401470 extends FiniteSequence {

  private static void search(final long[] counts, final long value, final int used, final int length) {
    for (int d = length == 0 ? 1 : 0; d < 10; ++d) {
      if ((used & (1 << d)) == 0) {
        final long n = value * 10 + d;
        if (n % (length + 1) == 0) {
          ++counts[length + 1];
        }
        search(counts, n, used | (1 << d), length + 1);
      }
    }
  }

  /** Construct the sequence. */
  public A401470() {
    super(1, FINITE, new Z[0]);
    final long[] counts = new long[11];
    search(counts, 0, 0, 0);
    for (int k = 1; k <= 10; ++k) {
      add(Z.valueOf(counts[k]));
    }
  }
}
