package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A235623 Numbers n for which in the prime power factorization of n!, the numbers of exponents 1 and &gt;1 are equal.
 * @author Georg Fischer, Gregory Morse
 */
public class A235623 extends FiniteSequence {

  /** Construct the sequence. */
  public A235623() {
    super(1, FINITE, new Z[0]);
    // Ehrhart's inequality gives pi(n) < 2*pi(n/2) for n >= 22.
    for (int n = 0; n < 22; ++n) {
      if (Functions.PRIME_PI.i(n) == 2 * Functions.PRIME_PI.i(n / 2)) {
        add(Z.valueOf(n));
      }
    }
  }
}
