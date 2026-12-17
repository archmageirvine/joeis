package irvine.oeis.a158;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A158242 Smallest n-digit number with distinct digits such that every k-digit substring (k &lt;= n) taken from the left is divisible by k (k = 1..n).
 * @author Georg Fischer, Gregory Morse
 */
public class A158242 extends FiniteSequence {

  private static long search(final long prefix, final int used, final int k, final int digits) {
    if (k > digits) {
      return prefix;
    }
    for (int d = k == 1 ? 1 : 0; d < 10; ++d) {
      final long n = prefix * 10 + d;
      if ((used & (1 << d)) == 0 && n % k == 0) {
        final long t = search(n, used | (1 << d), k + 1, digits);
        if (t != 0) {
          return t;
        }
      }
    }
    return 0;
  }

  /** Construct the sequence. */
  public A158242() {
    super(1, FINITE, new Z[0]);
    for (int digits = 1; digits <= 10; ++digits) {
      add(Z.valueOf(search(0, 0, 1, digits)));
    }
  }
}
