package irvine.oeis.a334;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A334537 a(n) is the largest n-digit number using each digit 0 to n-1 once, such that the numbers formed by its last k digits are divisible by k, (k = 1..n).
 * @author Georg Fischer, Gregory Morse
 */
public class A334537 extends FiniteSequence {

  private static long largest(final int n, final int k, final int used, final long place, final long suffix) {
    if (k == n) {
      return suffix;
    }
    long best = -1;
    for (int d = 0; d < n; ++d) {
      final long t = d * place + suffix;
      if ((used & (1 << d)) == 0 && t % (k + 1) == 0 && (k + 1 < n || n == 1 || d != 0)) {
        best = Math.max(best, largest(n, k + 1, used | (1 << d), 10 * place, t));
      }
    }
    return best;
  }

  /** Construct the sequence. */
  public A334537() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 10; ++n) {
      add(Z.valueOf(largest(n, 0, 0, 1, 0)));
    }
  }
}
