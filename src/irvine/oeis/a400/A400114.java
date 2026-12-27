package irvine.oeis.a400;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A400114 Numbers whose substrings are pairwise coprime.
 * @author Sean A. Irvine, Gregory Morse
 */
public class A400114 extends FiniteSequence {

  private static boolean is(final int k) {
    final String s = String.valueOf(k);
    long product = 1;
    for (int i = 0; i < s.length(); ++i) {
      for (int j = i + 1; j <= s.length(); ++j) {
        final int t = Integer.parseInt(s.substring(i, j));
        if (Functions.GCD.l(product, t) != 1) {
          return false;
        }
        product *= t;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A400114() {
    super(1, FINITE, new Z[0]);
    // Four digits give five prefix sums mod 3 and hence at least two substrings divisible by 3.
    for (int k = 1; k < 1000; ++k) {
      if (is(k)) {
        add(Z.valueOf(k));
      }
    }
  }
}
