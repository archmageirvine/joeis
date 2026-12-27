package irvine.oeis.a306;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A306788 Numbers k such that all digits in k are different and for each digit d it is true that k = d (mod sum of digits(k) - d).
 * @author Georg Fischer, Gregory Morse
 */
public class A306788 extends FiniteSequence {

  private static boolean is(final long n, final int sum, final int mask) {
    for (int m = mask; m != 0; m &= m - 1) {
      final int d = Integer.numberOfTrailingZeros(m);
      if (sum == d || n % (sum - d) != d) {
        return false;
      }
    }
    return true;
  }

  private static void search(final TreeSet<Long> values, final long n, final int sum, final int mask) {
    if (is(n, sum, mask)) {
      values.add(n);
    }
    for (int d = 0; d < 10; ++d) {
      if ((mask & (1 << d)) == 0) {
        search(values, n * 10 + d, sum + d, mask | (1 << d));
      }
    }
  }

  /** Construct the sequence. */
  public A306788() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Long> values = new TreeSet<>();
    for (int d = 1; d <= 9; ++d) {
      search(values, d, d, 1 << d);
    }
    for (final long n : values) {
      add(Z.valueOf(n));
    }
  }
}
