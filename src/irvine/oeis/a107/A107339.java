package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A107339 Longest sequence of n-digit n-almost primes formed by beginning with a single-digit prime and appending a single decimal digit to each previous term.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A107339 extends FiniteSequence {

  private static long longest(final long n, final int length) {
    long best = n;
    for (int d = n == 0 ? 1 : 0; d < 10; ++d) {
      final long t = 10 * n + d;
      if (Functions.BIG_OMEGA.i(t) == length) {
        best = Math.max(best, longest(t, length + 1));
      }
    }
    return best;
  }

  /** Construct the sequence. */
  public A107339() {
    super(1, FINITE, new Z[0]);
    final String s = String.valueOf(longest(0, 1));
    for (int k = 1; k <= s.length(); ++k) {
      add(new Z(s.substring(0, k)));
    }
  }
}
