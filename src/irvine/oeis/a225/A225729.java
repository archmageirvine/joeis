package irvine.oeis.a225;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A225729 Numbers n such that n &lt; d(n)^(21/10), where d(n) is the number of divisors of n.
 * @author Georg Fischer, Gregory Morse
 */
public class A225729 extends FiniteSequence {

  A225729(final int power) {
    super(1, FINITE, new Z[0]);
    // For power <= 22, n^2 < d(n)^22/n^8. Maximizing (e+1)^22/p^(8e)
    // at each prime gives n = 2^3 * 3^2 * 5, so n < 24^11/360^4.
    final int limit = (int) (Z.valueOf(24).pow(11).longValueExact() / 360 / 360 / 360 / 360);
    final int[] tau = new int[limit + 1];
    for (int k = 1; k <= limit; ++k) {
      for (int j = k; j <= limit; j += k) {
        ++tau[j];
      }
      if (Z.valueOf(k).pow(10).compareTo(Z.valueOf(tau[k]).pow(power)) < 0) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A225729() {
    this(21);
  }
}
