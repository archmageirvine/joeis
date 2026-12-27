package irvine.oeis.a125;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A125722 Greatest product of two numbers made up together of decimal digits 0 to n once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A125722 extends FiniteSequence {

  private static long maximum(final int n) {
    final Permutation perm = new Permutation(n + 1);
    long best = 0;
    int[] p;
    while ((p = perm.next()) != null) {
      if (p[0] != 0) {
        long left = 0;
        for (final int digit : p) {
          left = 10 * left + digit;
        }
        // By symmetry it suffices to put the shorter factor on the right.
        long right = 0;
        long pow = 1;
        for (int k = n; k > n / 2; --k) {
          right += p[k] * pow;
          left /= 10;
          pow *= 10;
          final long product = left * right;
          if (p[k] != 0 && product > best) {
            best = product;
          }
        }
      }
    }
    return best;
  }

  /** Construct the sequence. */
  public A125722() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n < 10; ++n) {
      add(Z.valueOf(maximum(n)));
    }
  }
}
