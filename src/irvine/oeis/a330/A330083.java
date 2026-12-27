package irvine.oeis.a330;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A330083 a(n) is the smallest number k &gt; 0 such that for each b = 2..n the base-b expansion of k has exactly n - b zeros.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A330083 extends FiniteSequence {

  /** Construct the sequence. */
  public A330083() {
    super(2, FINITE, new int[0]);
    // Every zero in base 4 accounts for two binary zeros: 2(n-4) <= n-2.
    for (int n = 2; n <= 6; ++n) {
      int k = 1;
      while (!is(k, n)) {
        ++k;
      }
      add(Z.valueOf(k));
    }
  }

  private static boolean is(final int k, final int n) {
    for (int b = 2; b <= n; ++b) {
      int zeros = 0;
      for (int v = k; v != 0; v /= b) {
        if (v % b == 0) {
          ++zeros;
        }
      }
      if (zeros != n - b) {
        return false;
      }
    }
    return true;
  }
}
