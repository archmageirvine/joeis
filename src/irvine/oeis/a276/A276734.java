package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A276734 Numbers k such that the number of divisors of k equals the integer part of the geometric mean of the divisors of k.
 * @author Georg Fischer, Gregory Morse
 */
public class A276734 extends FiniteSequence {

  /** Construct the sequence. */
  public A276734() {
    super(1, FINITE, new Z[0]);
    // The maxima of (e+1)/p^(e/3) occur at e=3,2,1,1 for p=2,3,5,7,
    // and at e=0 for larger p. Hence tau(n) < 4*cbrt(n) < floor(sqrt(n))
    // for n >= 5^6.
    final int[] tau = new int[15625];
    for (int n = 1; n < tau.length; ++n) {
      for (int k = n; k < tau.length; k += n) {
        ++tau[k];
      }
      if (tau[n] == (int) Math.sqrt(n)) {
        add(Z.valueOf(n));
      }
    }
  }
}
