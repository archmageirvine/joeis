package irvine.oeis.a289;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A289178 Numbers n such that binomial(2*n,n) &lt; (2*n)^pi(n).
 * @author Georg Fischer, Gregory Morse
 */
public class A289178 extends FiniteSequence {

  /** Construct the sequence. */
  public A289178() {
    super(1, FINITE, new Z[0]);
    // The Ecklund-Eggleton inequality excludes n >= 202.
    for (int n = 1; n < 202; ++n) {
      if (Binomial.binomial(2L * n, n).compareTo(Z.valueOf(2L * n).pow(Functions.PRIME_PI.i(n))) < 0) {
        add(Z.valueOf(n));
      }
    }
  }
}
